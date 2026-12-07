import React, {useEffect, useState} from 'react'

export default function Reports({role, api}) {
  const [reports, setReports] = useState(null)
  const [message, setMessage] = useState('')
  const [busy, setBusy] = useState(false)
  const [revision, refresh] = useState(0)
  useEffect(() => {
    let active = true
    api('/reports').then(rows => { if (active) setReports(rows) })
      .catch(error => { if (active) setMessage(error.message) })
    return () => { active = false }
  }, [revision, api])

  async function change(path, method, data, success, form) {
    setBusy(true)
    try {
      await api(path, method, data)
      form?.reset()
      setMessage(success)
      refresh(value => value + 1)
    } catch (error) { setMessage(error.message) }
    finally { setBusy(false) }
  }
  function submit(event) {
    event.preventDefault()
    const form = event.currentTarget
    change('/reports', 'POST', Object.fromEntries(new FormData(form)), 'Report submitted.', form)
  }
  return <div className="reports"><h2>{role === 'Student' ? 'My reports' : 'Report review'}</h2>
    {role === 'Student' && <form onSubmit={submit}><div className="fields">
      <label>Report title<input name="title" required maxLength={120}/></label>
      <label>Description<textarea name="description" required maxLength={4000} rows={4}/></label>
    </div><button className="primary" disabled={busy}>Submit report</button></form>}
    <p role="status">{message}</p>
    <button disabled={busy} onClick={() => {setMessage(''); refresh(n => n+1)}}>Refresh reports</button>
    {reports === null ? !message && <p>Loading reports…</p> : reports.length === 0 ? <p>No reports yet.</p> :
      reports.map(report => <article key={report.id}><h3>{report.title}</h3>
        <small>#{report.id} · Student {report.studentId} · {new Date(report.createdAt).toLocaleDateString()}</small>
        <p className="description">{report.description}</p><strong>{report.status.replaceAll('_',' ')}</strong>
        {role !== 'Student' && <div>{['IN_REVIEW','RESOLVED'].filter(status => status !== report.status).map(status =>
          <button key={status} disabled={busy} onClick={() => change('/reports/'+report.id+'/status','PATCH',{status},'Status updated.')}>
            {status === 'RESOLVED' ? 'Mark resolved' : 'Mark in review'}</button>)}</div>}
      </article>)}
  </div>
}

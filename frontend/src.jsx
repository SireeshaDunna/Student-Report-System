import React, {useEffect, useState} from 'react'
import {createRoot} from 'react-dom/client'
import Reports from './Reports.jsx'
import './style.css'

const labels = {id:'ID',username:'Username',password:'Password',sroll:'Roll number',sbranch:'Branch',syear:'Year',scontact:'Contact number',semail:'Email',gender:'Gender',email:'Email',mobileno:'Mobile number',empid:'Employee ID'}
const student = ['id','username','sroll','sbranch','syear','scontact','semail']
const faculty = ['id','username','empid','gender','email','mobileno']
const numbers = ['id','sroll','syear','empid']
const apiBase = import.meta.env.VITE_API_BASE ?? (import.meta.env.DEV ? '/api' : '')

async function api(path, method='GET', data) {
  let res
  try {
    res = await fetch(apiBase + path, {method, headers:data ? {'Content-Type':'application/json'} : {}, body:data ? JSON.stringify(data) : undefined})
  } catch { throw new Error('Cannot reach Spring Boot. Check that the backend is running.') }
  const result = await res.text()
  if (!res.ok) {
    if (path.startsWith('/check') && (res.status === 401 || result.includes('Student not found'))) throw new Error('Check your role, username and password.')
    throw new Error('The request failed (' + res.status + '). Please try again.')
  }
  if (res.headers.get('content-type')?.includes('json')) return JSON.parse(result)
  if (/not found/i.test(result)) throw new Error(result)
  return result
}
function publicRecord(row, keys) {
  return Object.fromEntries(keys.map(k => [k,row[k]]))
}
function Fields({title, fields, initial={}, submit, action, locked=[], login=false}) {
  const [notice,setNotice] = useState(''), [busy,setBusy] = useState(false)
  async function handle(e) {
    e.preventDefault()
    if (busy) return
    const data = Object.fromEntries(new FormData(e.currentTarget))
    for (const k of numbers) if (k in data) data[k]=Number(data[k])
    setBusy(true); setNotice('')
    try { setNotice(await action(data) || '') } catch(err) { setNotice(err.message) }
    finally { setBusy(false) }
  }
  return <form onSubmit={handle}><h2>{title}</h2><div className={fields.length>2?'fields grid':'fields'}>{fields.map(k=><label key={k}>{labels[k]}<input name={k} required readOnly={locked.includes(k)} defaultValue={initial[k]??''} autoComplete={k==='password'?(login?'current-password':'new-password'):k==='username'?'username':undefined} type={numbers.includes(k)?'number':k==='password'?'password':k.endsWith('email')?'email':k==='scontact'||k==='mobileno'?'tel':'text'} min={numbers.includes(k)?1:undefined} max={numbers.includes(k)?(k==='sroll'?Number.MAX_SAFE_INTEGER:2147483647):undefined} maxLength={k==='mobileno'?10:undefined}/></label>)}</div><button className="primary" disabled={busy}>{busy?'Please wait…':submit}</button><p role="status">{notice}</p></form>
}
function Admin() {
  const [tab,choose]=useState('Students'), [rows,setRows]=useState(null), [error,fail]=useState(''), [version,reload]=useState(0), [pending,setPending]=useState(false)
  const students=tab==='Students', keys=students?student:faculty
  useEffect(()=>{
    let active=true
    setRows(null); fail('')
    if(tab!=='Add faculty') api(students?'/viewallstudents':'/viewallfaculties').then(list=>{
      if(active) setRows(list.map(row=>publicRecord(row,keys)))
    }).catch(e=>{if(active) fail(e.message)})
    return ()=>{active=false}
  },[tab,version])
  async function remove(row) {
    if(!window.confirm('Delete '+row.username+' (ID '+row.id+')?')) return
    setPending(true)
    try {
      await api((students?'/deletestudent?sid=':'/deletefaculty?fid=')+row.id,'DELETE')
      reload(v=>v+1)
    } catch(e){fail(e.message)} finally {setPending(false)}
  }
  return <><nav>{['Students','Faculty','Add faculty'].map(t=><button key={t} disabled={pending} aria-pressed={tab===t} onClick={()=>choose(t)}>{t}</button>)}</nav>
  {tab==='Add faculty'?<Fields title="Add faculty" fields={[...faculty,'password']} submit="Create account" action={async data=>{
    const list=await api('/viewallfaculties')
    if(list.some(row=>row.id===data.id)) throw new Error('This faculty ID is already in use.')
    await api('/addfaculty','POST',data); choose('Faculty')
  }}/>:<><h2>{tab} directory</h2>{error&&<p role="alert">{error} <button onClick={()=>reload(v=>v+1)}>Retry</button></p>}
  {rows===null?!error&&<p>Loading records…</p>:rows.length===0?<p>No records yet.</p>:<div className="scroll"><table><caption>{rows.length} records</caption><thead><tr>{keys.map(k=><th key={k}>{labels[k]}</th>)}<th>Action</th></tr></thead><tbody>{rows.map(row=><tr key={row.id}>{keys.map(k=><td key={k}>{row[k]}</td>)}<td><button disabled={pending} onClick={()=>remove(row)}>Delete</button></td></tr>)}</tbody></table></div>}</>}</>
}
function App(){
  const [role,setRole]=useState('Student'),[user,setUser]=useState(null),[register,setRegister]=useState(false),[edit,setEdit]=useState(false),[notice,tell]=useState('')
  const keys=role==='Faculty'?faculty:student
  async function signOut(){
    try { await api('/logout', 'POST'); setUser(null); setEdit(false); tell('') }
    catch(error){ window.alert(error.message) }
  }
  return <><header><b className="mark" aria-hidden="true">SR</b><strong>Student Representative System</strong>{user&&<button onClick={signOut}>Sign out</button>}</header>
  <main><aside><div className="seal" aria-hidden="true">SR</div><h1>{user?role+' workspace':'Campus portal'}</h1><p>{user?user.username:'Sign in to access your student, faculty or administrator workspace.'}</p></aside><section>
  {!user?<>{!register&&<nav aria-label="Account role">{['Student','Faculty','Admin'].map(r=><button aria-pressed={role===r} key={r} onClick={()=>{setRole(r);tell('')}}>{r}</button>)}</nav>}
  {register?<Fields title="Student registration" fields={[...student,'password']} submit="Create student account" action={async data=>{await api('/registration','POST',data);setRegister(false);tell('Account created. Sign in below.')}}/>:<Fields key={role} title={role+' sign in'} fields={['username','password']} login submit="Sign in" action={async data=>{
    const record=await api('/check'+role.toLowerCase()+'login','POST',data)
    if(!record?.username) throw new Error('Unexpected login response.')
    setUser(publicRecord(record,role==='Admin'?['username']:keys));tell('')
  }}/>}
  {notice&&<p role="status">{notice}</p>}{role==='Student'&&<button className="link" onClick={()=>{setRegister(!register);tell('')}}>{register?'Back to sign in':'Create a student account'}</button>}</>:
  role==='Admin'?<Admin/>:edit?<><Fields title="Edit profile" fields={[...student,'password']} initial={user} locked={['id']} submit="Save profile" action={async data=>{await api('/updateprofile','PUT',data);setUser(publicRecord(data,student));setEdit(false);tell('Profile updated.')}}/><button onClick={()=>setEdit(false)}>Cancel</button></>:<><h2>My profile</h2><dl>{keys.map(k=><div key={k}><dt>{labels[k]}</dt><dd>{user[k]??'—'}</dd></div>)}</dl>{role==='Student'&&<button className="primary" onClick={()=>setEdit(true)}>Edit profile</button>}<p role="status">{notice}</p></>}
  {user && <Reports role={role} api={api}/>}
  </section></main></>
}
createRoot(document.getElementById('root')).render(<App/>)

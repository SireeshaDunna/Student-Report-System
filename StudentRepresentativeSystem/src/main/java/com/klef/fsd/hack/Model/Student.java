package com.klef.fsd.hack.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_table")
public class Student {

    @Id
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "student_branch")
    private String sbranch;

    @Column(name = "student_roll")
    private long sroll;

    @Column(name = "student_year")
    private int syear;

    @Column(name = "student_contact")
    private String scontact;

    @Column(name = "student_email")
    private String semail;
    
    public Long getId() {
        return studentId;
    }

    public void setId(Long studentId) {
        this.studentId = studentId;
    }
    
    public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@com.fasterxml.jackson.annotation.JsonProperty(access = com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY)
    public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
    

    public long getSroll() {
        return sroll;
    }

    public void setSroll(long sroll) {
        this.sroll = sroll;
    }

    public String getSbranch() {
        return sbranch;
    }

    public void setSbranch(String sbranch) {
        this.sbranch = sbranch;
    }

    public int getSyear() {
        return syear;
    }

    public void setSyear(int syear) {
        this.syear = syear;
    }

    public String getScontact() {
        return scontact;
    }

    public void setScontact(String scontact) {
        this.scontact = scontact;
    }

    public String getSemail() {
        return semail;
    }

    public void setSemail(String semail) {
        this.semail = semail;
    }

    @Override
    public String toString() {
        return "Student [id=" + studentId + ", username=" + username + ", password=" + password + ", sroll=" + sroll +
                ", sbranch=" + sbranch + ", syear=" + syear + ", scontact=" + scontact + ", semail=" + semail + "]";
    }

	

}

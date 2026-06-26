package com.job.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class User 
{
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private long id;
  @Column
  private String name;
  @Column(unique=true)
  private String email;
  @Column
  private String password;
  @Column
  private String phoneno;
  @Column
  private String gender;
  @Column
  private String jobType; 
  @Column
  private String resumePath;
  
  
  public long getId() {
	return id;
  }
  public void setId(long id) {
	this.id = id;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getEmail() {
	return email;
  }
  public void setEmail(String email) {
	this.email = email;
  }
  public String getPassword() {
	return password;
  }
  public void setPassword(String password) {
	this.password = password;
  }
  public String getPhoneno() {
	return phoneno;
  }
  public void setPhoneno(String phoneno) {
	this.phoneno = phoneno;
  }
  public String getGender() {
	return gender;
  }
  public void setGender(String gender) {
	this.gender = gender;
  }
  
  public String getJobType() {
		return jobType;
	}
	  public void setJobType(String jobType) {
		this.jobType = jobType;
      }
	  
	  public String getResumePath() {
			return resumePath;
		}
		  public void setResumePath(String resumePath) {
			this.resumePath = resumePath;
		  }
	  
}
package com.mysql.activemq.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "messages")
public class MessageEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeId;
    private String employeeName;
    private String department;
    private String message;

    public MessageEntity() {
    	
    }

    public MessageEntity(String employeeId, String employeeName, String department, String message) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.message = message;
    }
    public Long getId() {
    	return id; 
    }
    public String getEmployeeId() {
    	return employeeId; 
    	
    }
    public void setEmployeeId(String employeeId) {
    	this.employeeId = employeeId; 
    	
    }
    public String getEmployeeName() {
    	return employeeName; 
    	
    }
    public void setEmployeeName(String employeeName) {
    	this.employeeName = employeeName; 
    }
    public String getDepartment() {
    	return department; 
    	
    }
    public void setDepartment(String department) {
    	this.department = department; 
    }
    public String getMessage() {
    	return message; 
    	
    }
    public void setMessage(String message) {
    	this.message = message; 
    }

	@Override
	public String toString() {
		return "MessageEntity [id=" + id + ", employeeId=" + employeeId + ", employeeName=" + employeeName
				+ ", department=" + department + ", message=" + message + "]";
	}

    
}

package com.franco.apppikthootea.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "tuser")
public class User {

    @Id
    @Column(name = "idUser")
    private String idUser;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "role")
    private String role;

    @Column(name = "status")
    private String status;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;
   
    public String getIdUser() { 
    	return idUser; 
    }
    public void setIdUser(String idUser) { 
    	this.idUser = idUser; 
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
    public String getRole() { 
    	return role; 
    }
    public void setRole(String role) { 
    	this.role = role; 
    }
    public String getStatus() { 
    	return status; 
    }
    public void setStatus(String status) { 
    	this.status = status; 
    }
    public LocalDateTime getCreatedAt() { 
    	return createdAt; 
    }
    public void setCreatedAt(LocalDateTime createdAt) { 
    	this.createdAt = createdAt; 
    }
}
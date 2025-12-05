package com.franco.apppikthootea.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "tpictogram")
public class Pictogram {

    @Id
    @Column(name = "idPictogram")
    private String idPictogram;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "image")
    private String image;

    @ManyToOne
    @JoinColumn(name = "idCategory")
    private Category category;

    @Column(name = "createdAt")
    private LocalDateTime createdAt;

    public String getIdPictogram() { 
    	return idPictogram; 
    }
    public void setIdPictogram(String idPictogram) { 
    	this.idPictogram = idPictogram; 
    }
    public String getName() { 
    	return name; 
    }
    public void setName(String name) { 
    	this.name = name; 
    }
    public String getDescription() { 
    	return description; 
    }
    public void setDescription(String description) { 
    	this.description = description; 
    }
    public String getImage() { 
    	return image; 
    }
    public void setImage(String image) { 
    	this.image = image;
    }
    public Category getCategory() { 
    	return category; 
    }
    public void setCategory(Category category) { 
    	this.category = category; 
    }
    public LocalDateTime getCreatedAt() { 
    	return createdAt; 
    }
    public void setCreatedAt(LocalDateTime createdAt) { 
    	this.createdAt = createdAt; 
    }
}

package com.franco.apppikthootea.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tcategory")
public class Category {

    @Id
    @Column(name = "idCategory")
    private String idCategory;

    @Column(name = "name")
    private String name;

    @Column(name = "image")
    private String image;

    public String getIdCategory() { 
    	return idCategory; 
    }
    public void setIdCategory(String idCategory) { 
    	this.idCategory = idCategory; 
    }
    public String getName() { 
    	return name; 
    }
    public void setName(String name) { 
    	this.name = name; 
    }
    public String getImage() { 
    	return image; 
    }
    public void setImage(String image) { 
    	this.image = image; 
    }
}

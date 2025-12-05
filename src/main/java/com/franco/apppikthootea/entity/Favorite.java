package com.franco.apppikthootea.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tfavorite")
public class Favorite {

    @Id
    @Column(name = "idFavorite")
    private String idFavorite;

    @ManyToOne
    @JoinColumn(name = "idUser")
    private User user;

    @ManyToOne
    @JoinColumn(name = "idPictogram")
    private Pictogram pictogram;

    public String getIdFavorite() { 
    	return idFavorite; 
    }
    public void setIdFavorite(String idFavorite) { 
    	this.idFavorite = idFavorite; 
    }
    public User getUser() { 
    	return user; 
    }
    public void setUser(User user) { 
    	this.user = user; 
    }
    public Pictogram getPictogram() { 
    	return pictogram; 
    	}
    public void setPictogram(Pictogram pictogram) { 
    	this.pictogram = pictogram; 
    }
}

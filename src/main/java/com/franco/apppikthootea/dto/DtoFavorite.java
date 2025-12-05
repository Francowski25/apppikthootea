package com.franco.apppikthootea.dto;

public class DtoFavorite {
    private String idFavorite;
    private String idUser;
    private String idPictogram;
    private String pictogramName;
    private String pictogramImage;
	public String getIdFavorite() {
		return idFavorite;
	}
	public void setIdFavorite(String idFavorite) {
		this.idFavorite = idFavorite;
	}
	public String getIdUser() {
		return idUser;
	}
	public void setIdUser(String idUser) {
		this.idUser = idUser;
	}
	public String getIdPictogram() {
		return idPictogram;
	}
	public void setIdPictogram(String idPictogram) {
		this.idPictogram = idPictogram;
	}
	public String getPictogramName() {
		return pictogramName;
	}
	public void setPictogramName(String pictogramName) {
		this.pictogramName = pictogramName;
	}
	public String getPictogramImage() {
		return pictogramImage;
	}
	public void setPictogramImage(String pictogramImage) {
		this.pictogramImage = pictogramImage;
	}
}

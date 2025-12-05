package com.franco.apppikthootea.dto;

public class DtoPictograma {
    private String idPictogram;
    private String name;
    private String description;
    private String image;
    private String idCategory;
    private String categoryName;
    private String createdAt;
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
	public String getIdCategory() {
		return idCategory;
	}
	public void setIdCategory(String idCategory) {
		this.idCategory = idCategory;
	}
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}
}

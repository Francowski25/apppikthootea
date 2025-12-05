CREATE DATABASE pikthootea;
USE pikthootea;

CREATE TABLE tuser (
    idUser varchar(37) PRIMARY KEY,
    name varchar(100) NOT NULL,
	email varchar(100) not null,
    password varchar(255) NOT NULL,
    role ENUM('administrador','user') DEFAULT 'user',
	status ENUM('activo', 'desactivo'),
    createdAt datetime not null
);

CREATE TABLE tcategory (
    idCategory varchar(37) PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    image varchar(255) not null
);

CREATE TABLE tpictogram (
    idPictogram varchar(37) PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    description TEXT,
    image VARCHAR(255) NOT NULL,
    idCategory varchar(37) NOT NULL,
    createdAt datetime not null,
    FOREIGN KEY (idCategory) REFERENCES tcategory(idCategory)
);

CREATE TABLE tfavorite (
    idFavorite varchar(37) PRIMARY KEY,
    idUser varchar(37)  NOT NULL,
    idPictogram varchar(37)  NOT NULL,
    FOREIGN KEY (idUser) REFERENCES tuser(idUser),
    FOREIGN KEY (idPictogram) REFERENCES tpictogram(idPictogram)
);

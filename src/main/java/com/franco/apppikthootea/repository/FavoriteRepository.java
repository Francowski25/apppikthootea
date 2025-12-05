package com.franco.apppikthootea.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.franco.apppikthootea.entity.Favorite;

public interface FavoriteRepository extends JpaRepository<Favorite, String> {

}

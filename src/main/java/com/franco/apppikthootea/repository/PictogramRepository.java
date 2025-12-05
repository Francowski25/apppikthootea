package com.franco.apppikthootea.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.franco.apppikthootea.entity.Pictogram;

@Repository
public interface PictogramRepository extends JpaRepository<Pictogram, String> {

}

package com.franco.apppikthootea.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.franco.apppikthootea.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, String> {
}

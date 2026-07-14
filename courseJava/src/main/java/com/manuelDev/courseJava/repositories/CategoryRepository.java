package com.manuelDev.courseJava.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manuelDev.courseJava.entities.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
	
}

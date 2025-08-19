package com.expenseTracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.expenseTracker.model.Category;

public interface CategoryRepository extends JpaRepository <Category,Long>{

}

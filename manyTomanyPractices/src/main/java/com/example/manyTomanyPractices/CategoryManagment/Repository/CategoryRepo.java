package com.example.manyTomanyPractices.CategoryManagment.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.manyTomanyPractices.Model.Categorys;
@Repository
public interface CategoryRepo extends JpaRepository<Categorys,Integer> {

}

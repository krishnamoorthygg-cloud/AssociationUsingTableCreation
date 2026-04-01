package com.example.manyTomanyPractices.userManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.manyTomanyPractices.Model.User;
@Repository
public interface  UserRepo  extends JpaRepository<User,Integer>{

}

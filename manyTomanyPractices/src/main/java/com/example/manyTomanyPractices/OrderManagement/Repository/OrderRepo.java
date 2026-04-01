package com.example.manyTomanyPractices.OrderManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.manyTomanyPractices.Model.OrderDetails;
@Repository
public interface OrderRepo extends JpaRepository<OrderDetails,Integer>{

}

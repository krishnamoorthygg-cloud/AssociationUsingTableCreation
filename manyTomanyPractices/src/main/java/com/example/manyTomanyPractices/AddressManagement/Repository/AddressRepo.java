package com.example.manyTomanyPractices.AddressManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.manyTomanyPractices.Model.Address;
@Repository
public interface AddressRepo extends JpaRepository<Address,Integer>{

}

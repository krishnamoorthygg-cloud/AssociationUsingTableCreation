package com.example.manyTomanyPractices.userManagement.DTO;

import java.util.List;

import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.OrderDetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {

	private String name;
	private String email;
	private String mobileNumber;
	private AddressRequestDTO address;
	private List<OrderDetails> order;
	
	
}

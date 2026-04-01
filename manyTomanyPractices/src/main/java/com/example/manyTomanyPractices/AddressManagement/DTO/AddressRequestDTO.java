package com.example.manyTomanyPractices.AddressManagement.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequestDTO {

	private String street;
	private String city;
	private String loc;
	
}

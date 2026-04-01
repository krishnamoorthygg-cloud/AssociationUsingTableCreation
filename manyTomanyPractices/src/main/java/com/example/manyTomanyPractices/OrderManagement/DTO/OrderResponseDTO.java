package com.example.manyTomanyPractices.OrderManagement.DTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDTO {

	private LocalDateTime orderdate;
	private String status;
}

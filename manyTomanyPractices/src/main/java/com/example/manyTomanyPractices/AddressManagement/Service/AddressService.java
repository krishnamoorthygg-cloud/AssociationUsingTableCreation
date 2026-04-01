package com.example.manyTomanyPractices.AddressManagement.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.manyTomanyPractices.AddressManagement.AddressMapper.AddressMapper;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressRequestDTO;
import com.example.manyTomanyPractices.AddressManagement.DTO.AddressResponseDTO;
import com.example.manyTomanyPractices.AddressManagement.Repository.AddressRepo;
import com.example.manyTomanyPractices.Model.Address;
import com.example.manyTomanyPractices.Model.User;
import com.example.manyTomanyPractices.userManagement.Repository.UserRepo;


@Service
public class AddressService  implements AddressServiceInterface{

	@Autowired
	private UserRepo repo;
	@Autowired
	AddressRepo addRepo;
	@Override
	public AddressRequestDTO add(int roll, AddressRequestDTO a) {
		 User user= repo.findById(roll).orElseThrow(()->new RuntimeException("No record found"));
		   Address address=new Address();
		           address.setCity(a.getCity());
		           address.setLoc(a.getLoc());
		           address.setStreet(a.getStreet());
		           user.setAddress(address);
		           addRepo.save(address);
		           repo.save(user);
		return a;
	}
	@Override
	public List<AddressResponseDTO> getAddress() {
		List<Address> address= addRepo.findAll();
		             return  address.stream().map(AddressMapper::responseDTO).toList();
		 }
	@Override
	public String updateAddress(int userId, AddressRequestDTO request) {
		 User user=repo.findById(userId).orElseThrow(()->new RuntimeException("No Record Found"));
		   Address address=user.getAddress();
		   address.setCity(request.getCity());
		   address.setLoc(request.getLoc());
		   address.setStreet(request.getStreet());
		   user.setAddress(address);
		   address.setUser(user);
		   addRepo.save(address);
		return "Successfully updated...";
	}
	@Override
	public String deleteAddress(int userId, int addressId) {
		User user=repo.findById(userId).orElseThrow(()->new RuntimeException("No Record found"));
		    Address address=user.getAddress();
		    Address  newuser= addRepo.findById(addressId).get();
		    if(address.getId()==newuser.getId())
		    {
		    	 user.setAddress(null);
		    	 newuser.setUser(null);
		    	addRepo.delete(newuser);
		    }
		    repo.save(user);
		return "Successfully Deleted....";
	}

}

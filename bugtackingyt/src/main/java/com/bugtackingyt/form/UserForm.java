package com.bugtackingyt.form;


import javax.validation.constraints.NotEmpty;

import com.bugtackingyt.dto.BaseDTO;
import com.bugtackingyt.dto.UserDTO;
import com.bugtackingyt.utlity.DataUtility;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserForm extends BaseDTO {


	@NotEmpty(message = "First Name is required")
	private String firstName;
	
	@NotEmpty(message = "Last Name is required")
    private String lastName;

	private String dob;
	private String gender;
	
	@NotEmpty(message = "Email is required")
	private String email;

	@NotEmpty(message = "Password is required")
    private String password;
	
	@NotEmpty(message = "Phone Number is required")
	private String phoneNumber;
	
	

	public UserDTO getDTO() {
		// TODO Auto-generated method stub
	UserDTO dto = new UserDTO();
	dto.setId(id);
	dto.setFirstName(firstName);
	dto.setLastName(lastName);
	dto.setDob(DataUtility.getDate1(dob));
	dto.setGender(gender);
	dto.setEmail(email);
	dto.setPassword(password);
	dto.setPhoneNumber(phoneNumber);
		
		return dto;
	}
	

	public void populate(UserDTO dto) {
		id = dto.getId();
		firstName = dto.getFirstName();
		lastName = dto.getLastName();
		dob = DataUtility.getDateString1(dto.getDob());
		gender = dto.getGender();
		email = dto.getEmail();
		password = dto.getPassword();
		phoneNumber = dto.getPhoneNumber();
		
	}
	
}

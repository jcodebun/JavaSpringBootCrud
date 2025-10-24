package com.bugtackingyt.dto;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "user")
public class UserDTO extends BaseDTO {

	@Column(name = "firstName", length = 755)
	private String firstName;
	
	@Column(name = "lastName", length = 755)
	private String lastName;
	
	@Column(name = "dob", length = 755)
	private Date dob;
	
	@Column(name = "gender", length = 755)
	private String gender;
	
	@Column(name = "email", length = 755)
	private String email;
	
	@Column(name = "password", length = 755)
	private String password;
	
	@Column(name = "phoneNumber", length = 755)
	private String phoneNumber;
	
	@Column(name = "userRole", length = 755)
	private String userRole;

	@Override
	public String toString() {
		return "UserDTO [firstName=" + firstName + ", lastName=" + lastName + ", dob=" + dob + ", gender=" + gender
				+ ", email=" + email + ", password=" + password + ", phoneNumber=" + phoneNumber + ", userRole="
				+ userRole + "]";
	}
	
	
	
	
	
	
	
}

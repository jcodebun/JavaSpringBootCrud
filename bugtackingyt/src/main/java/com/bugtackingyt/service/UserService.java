package com.bugtackingyt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bugtackingyt.dao.UserDAO;
import com.bugtackingyt.dto.UserDTO;
import com.bugtackingyt.exeception.RecordNotFoundException;

@Service
public class UserService {

	@Autowired
	public UserDAO userDao;
	
	public UserDTO AddUser(UserDTO user) {
		UserDTO userDto = null;
		UserDTO udto = userDao.findByEmail(user.getEmail());
		
		if(udto == null) {
			userDto = 	userDao.save(user);
		}else {
			throw new RecordNotFoundException("Email is alredy Registered..");
		}
		
		return userDto;

	}
	
	public UserDTO login(UserDTO user) {
		
		UserDTO userDTO = 	userDao.findByEmailAndPassword(user.getEmail(), user.getPassword());
		
		return userDTO;
		
	}
	
	// Get User list from DAO
	public List<UserDTO> list(){
		return userDao.findAll();
	}
	
	public UserDTO userById(long id) {
		
	return	userDao.findById(id);
		
	}

	public UserDTO update(UserDTO dto) {
		return userDao.saveAndFlush(dto);
	}
	
	public void delete(long id) {
		
		userDao.deleteById(id);
	}
	
}

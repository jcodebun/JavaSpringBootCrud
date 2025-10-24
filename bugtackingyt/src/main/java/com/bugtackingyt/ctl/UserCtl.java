package com.bugtackingyt.ctl;


import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bugtackingyt.dto.UserDTO;
import com.bugtackingyt.exeception.RecordNotFoundException;
import com.bugtackingyt.form.UserForm;
import com.bugtackingyt.service.UserService;


@Controller
public class UserCtl {

	@Autowired
	public UserService userService;
	
	@GetMapping("/registration")
	public String registrationPage(@ModelAttribute("form")UserForm form) {
		
		return "registration";
	}
	
	@GetMapping("/login")
	public String loginPage(@ModelAttribute("form")UserForm form) {
		
		return "login";
	}
	
	@PostMapping("/AddUser")
	public String save(@Valid @ModelAttribute("form")UserForm form, BindingResult bindingResult, Model model ) {

		try {

			
			
			if(bindingResult.hasErrors()) {
				System.out.println("bindingResult: "+bindingResult);
				return "registration";
			}else {
				UserDTO user = (UserDTO)form.getDTO();
				System.out.println("User ID: "+user.getId());
				if(form.getId()>0) {
					// Update User
					user.setUserRole("User");
					userService.update(user);
					model.addAttribute("success", "User is updated Successfully...");
					
				}else {
					// Add User
					
					user.setUserRole("User");
					userService.AddUser(user);
					model.addAttribute("success", "User is registed Successfully.......");
				}
	
			}
			return "registration";
		}catch (RecordNotFoundException e) {
			// TODO: handle exception
			model.addAttribute("error", e.getMessage());
			e.printStackTrace();
		

			return "registration";
		}	
	}
	

	// Get User list from service.............
	@GetMapping("/UserList")
	public String list(@ModelAttribute("form")UserForm form, Model model) {
		
		List<UserDTO> list = null;
		try {
			list = userService.list();	
			list =	list.stream().filter(l->l.getUserRole().equals("User")).collect(Collectors.toList());

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		model.addAttribute("list", list);

		return "userlist";
	}
	
	
	@GetMapping("/userEdit")
    public String Update(@ModelAttribute("form")UserForm form, Model model, @RequestParam("id")long id) {
		
		UserDTO uDto = userService.userById(id);		
		form.populate(uDto);
		model.addAttribute("bean", uDto);
		
		return "registration";
	}
	
	@GetMapping("/userDelete")
	public String delete(@ModelAttribute("form")UserForm form, Model model, @RequestParam("id")long id) {
		userService.delete(id);
		model.addAttribute("success", "User Is deleted..");
		
		
		List<UserDTO> list = null;
		try {
			list = userService.list();	
			list =	list.stream().filter(l->l.getUserRole().equals("User")).collect(Collectors.toList());

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		model.addAttribute("list", list);

		
		
		
		return "userlist";
	}

	
	}

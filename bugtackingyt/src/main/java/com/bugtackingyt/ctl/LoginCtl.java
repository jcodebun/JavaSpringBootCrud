package com.bugtackingyt.ctl;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bugtackingyt.dto.UserDTO;
import com.bugtackingyt.exeception.RecordNotFoundException;
import com.bugtackingyt.form.UserForm;
import com.bugtackingyt.service.UserService;

@Controller
public class LoginCtl {
	
	
	@Autowired
	UserService userService;
	
	@PostMapping("/auth")
	public String save(@Valid @ModelAttribute("form")UserForm form, BindingResult bindingResult,HttpSession session,  Model model ) {
		UserDTO user = (UserDTO)form.getDTO();
    	
    	System.out.println("user: "+user);
		try {	
		    	System.out.println("user1: "+user);
		    	UserDTO userDto =	userService.login(user);
		    	System.out.println("userDto: "+userDto);
		    	if(userDto!=null) {
		    		session.setAttribute("user", userDto);
		    		return "welcome";
		    	}else {
		    		model.addAttribute("error", "Invalid Username or Password.");
		    		return "login";
		    	}
		    
			
		}catch (RecordNotFoundException e) {
			// TODO: handle exception
			model.addAttribute("error", e.getMessage());
			e.printStackTrace();
			return "login";
		}
	    
		
		
			
		
	}

}

package com.bugtackingyt.ctl;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.bugtackingyt.dto.UserDTO;
import com.bugtackingyt.form.UserForm;

@Controller
public class LogoutCtl {

	
	@GetMapping("/logout")
	public String logout(@Valid @ModelAttribute("form")UserForm form, BindingResult bindingResult, HttpSession session,  Model model) {
		
		UserDTO uDto = (UserDTO)session.getAttribute("user");
		System.out.println(uDto.getFirstName()+ " is Just logout....");
		
		session.invalidate();
		model.addAttribute("success", "Logout sucessfully..");
		
		return "login";
	}
}

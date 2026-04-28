package com.vcube.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.vcube.customer.model.Customerr;
import com.vcube.customer.service.Customerservice;

@Controller

public class CustomerController {
	
	@Autowired
	Customerservice custservice;

	@PostMapping("/insert")
	public String instertCustInfo(@ModelAttribute Customerr cust) {
		 custservice.insertCustomer(cust);
		 return "redirect:/";
	}
	
	@GetMapping("/")
	public String getCustdata(Model model) {
		model.addAttribute("customer", custservice.getAllCustomers());
		return "index";
	}
	
	@PostMapping("/update")
	public String getupdate(@ModelAttribute Customerr cust) {
		custservice.customerUpdate(cust);
		return "redirect:/";
	}
	
	@GetMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Long id) {
		custservice.deleteCustomer(id);
		return "redirect:/";
	}
	
	@GetMapping("/edit/{id}")
	public String editCustomerInfo(@PathVariable Long id,Model model) {
		Customerr c=custservice.editCustomer(id);
		model.addAttribute("customerObj", c);
		return "edit";
		
	}
	
	
}

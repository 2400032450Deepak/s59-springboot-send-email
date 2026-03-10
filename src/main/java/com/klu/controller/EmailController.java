package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.service.EmailManager;

@RestController
@RequestMapping("/email")
public class EmailController {
	@Autowired
EmailManager em;
	
//	http://localhost:8080/email/send?toemailid=0deepak2873i@gmail.com
	@PostMapping("/send")
	public String sendemail(@RequestParam String toemailid) {
		em.sendemail(toemailid);
		return "mail was sent successfully";
	}
}

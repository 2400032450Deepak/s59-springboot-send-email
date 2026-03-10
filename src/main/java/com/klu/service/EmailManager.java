package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailManager {
	@Autowired
JavaMailSender jms;
public void sendemail(String toemailid) {
	SimpleMailMessage smm = new SimpleMailMessage();
	smm.setTo(toemailid);
	smm.setSubject("Verification message");
	smm.setText("Kya haal hai");
	jms.send(smm);
}
}

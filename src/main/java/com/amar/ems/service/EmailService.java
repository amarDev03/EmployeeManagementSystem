package com.amar.ems.service;

public interface EmailService {
	
	void sendEmail(String to, String subject, String body);
}

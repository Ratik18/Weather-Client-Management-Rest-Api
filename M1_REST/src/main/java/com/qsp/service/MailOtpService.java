package com.qsp.service;

import com.qsp.requestdto.ClientSaveDto;

public interface MailOtpService {
	public String sendOtp(String emailid,ClientSaveDto dto);
	public String validateOtp(String emailid, String otp);
	
	// 🔹 For update
		public String sendUpdateOtp(String emailid, ClientSaveDto dto);
		public String validateUpdateOtp(String emailid, String otp);
}

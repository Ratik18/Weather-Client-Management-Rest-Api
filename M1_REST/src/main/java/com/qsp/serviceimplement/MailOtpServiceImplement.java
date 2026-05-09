package com.qsp.serviceimplement;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationEventPublisher;
//import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.qsp.entity.Client;
import com.qsp.event.ClientSaveEvent;
import com.qsp.exceptionhandling.AddClientException;
import com.qsp.repository.ClientRepostiry;
import com.qsp.requestdto.ClientSaveDto;
import com.qsp.service.MailOtpService;
import com.qsp.util.UserType;

@Service
public class MailOtpServiceImplement implements MailOtpService {
	
	@Autowired
	@Qualifier("otpholder")
	private Map<String, Object[]> otpholder;
	
	@Autowired
	private Random random;
	
	@Autowired
	private ApplicationEventPublisher publisher;
	
	@Autowired
	private JavaMailSender mailsender;
	
	@Autowired
	private ClientRepostiry clientrepo;

	@Override
	public String sendOtp(String emailid,ClientSaveDto dto) {
		emailid = emailid.trim();
		if(clientrepo.existsByEmail(emailid))
			throw new AddClientException("Email Already Exists for " + " Weather Report");
		
		
		try {
			Integer otp = random.nextInt(100000, 999999);
			Object value[]= {dto,otp+"",LocalDateTime.now().plusMinutes(2)};
			otpholder.put(emailid, value);
			SimpleMailMessage message = new SimpleMailMessage();
			message.setFrom("ratik7178@gmail.com");
			message.setTo(emailid);
			message.setSubject("OTP alert from Weather App");
			message.setText("Your OTP for gmail verification : "+otp);
			mailsender.send(message);
			return "Otp sent successfully to email id: "+emailid;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Invalid email id: "+emailid);
		}
		
	}

	@Override
	public String validateOtp(String emailid, String otp) {
		Object[] value = otpholder.get(emailid);
		if(value==null)
			throw new AddClientException("Register again");
		else if(LocalDateTime.now().isAfter((LocalDateTime)value[2]))
			throw new AddClientException("Otp expired ");
		String inmemeryotp = (String) value[1];
		if(otp.trim().equals(inmemeryotp)) {
			publisher.publishEvent(new ClientSaveEvent(emailid));
			return "Client Saved successfully";
		}
		else {
			throw new AddClientException("Invalid Otp");
		}
	}

	//---------- Update User Using OTP -----------------
	
	@Override
	public String sendUpdateOtp(String emailid, ClientSaveDto dto) {
		emailid = emailid.trim();
		// For update, email must already exist
				if(!clientrepo.existsByEmail(emailid))
					throw new AddClientException("Client not found with this email for update");

				try {
					Integer otp = random.nextInt(100000, 999999);
					Object value[]= {dto, otp+"", LocalDateTime.now().plusMinutes(2)};
					otpholder.put(emailid, value);

					SimpleMailMessage message = new SimpleMailMessage();
					message.setFrom("ratik7178@gmail.com");
					message.setTo(emailid);
					message.setSubject("OTP alert for Update - Weather App");
					message.setText("Your OTP for updating your details : " + otp);
					mailsender.send(message);

					return "Otp for update sent successfully to email id: " + emailid;
				} catch (Exception e) {
					e.printStackTrace();
					throw new RuntimeException("Invalid email id: " + emailid);
				}
	}

	@Override
	public String validateUpdateOtp(String emailid, String otp) {
		Object[] value = otpholder.get(emailid);
		if (value == null)
			throw new AddClientException("Update again");
		else if (LocalDateTime.now().isAfter((LocalDateTime) value[2]))
			throw new AddClientException("Otp expired ");

		String inmemeryotp = (String) value[1];
		if (!otp.trim().equals(inmemeryotp)) {
			throw new AddClientException("Invalid Otp");
		}

		// DTO stored when sendUpdateOtp was called
		ClientSaveDto dto = (ClientSaveDto) value[0];

		// Fetch existing client
		Client client = clientrepo.findByEmail(emailid)
				.orElseThrow(() -> new AddClientException("Client not found with email: " + emailid));

		// ===== Apply partial updates from DTO =====

		// name
		if (dto.getName() != null && !dto.getName().isBlank()) {
			client.setName(dto.getName());
		}

		// phoneNumber
		if (dto.getPhoneNumber() != null && !dto.getPhoneNumber().isBlank()) {
			client.setPhoneNumber(dto.getPhoneNumber());
		}

		// userType (dto has Integer)
		if (dto.getUserType() != null) {
			Integer userTypeIndex = dto.getUserType();
			UserType[] types = UserType.values();
			if (userTypeIndex < 0 || userTypeIndex >= types.length) {
				throw new AddClientException("Invalid userType index: " + userTypeIndex);
			}
			client.setUserType(types[userTypeIndex]);
		}

		// Email – usually we don't allow changing email here,
		// but if you want, uncomment below:
		/*
		if (dto.getEmail() != null && !dto.getEmail().isBlank()) {
			client.setEmail(dto.getEmail().trim());
		}
		*/

		clientrepo.save(client);

		// cleanup
		otpholder.remove(emailid);

		return "Client updated successfully";
	}

}

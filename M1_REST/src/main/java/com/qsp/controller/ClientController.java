package com.qsp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.entity.Client;
import com.qsp.modelmapper.ResponseEntityMapper;
import com.qsp.modelmapper.ResponseStructuremodelMapper;
import com.qsp.repository.ClientRepostiry;
import com.qsp.requestdto.ClientSaveDto;
import com.qsp.responsedto.ResponseStructure;
import com.qsp.service.MailOtpService;
import com.qsp.util.UserType;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;


import com.qsp.exceptionhandling.AddClientException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/client")
@Tag(name = "/client",description = "API's related to User")
public class ClientController {
	
	private final ResponseStructuremodelMapper responseStructuremapper;
	private final ResponseEntityMapper responseEntityMapper;
	private final MailOtpService mailservice;
	private final ClientRepostiry ClientRepostiry;
	
	@GetMapping("/registerpre")
	@Operation(description = "return all user type before add new user")
	public ResponseEntity<ResponseStructure> userRegistrationPreProcessing() {
		String[] payload= UserType.getAllTypes();
		ResponseStructure structure=responseStructuremapper.
				mapToResponseStructure(HttpStatus.OK,"aray",payload);
		return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
	
	// Task add ResponseEntity response structure
	
	@PostMapping
	@Operation(description = "Verify Client and send OTP to email")
	public ResponseEntity<ResponseStructure> verifyClient(@RequestBody ClientSaveDto dto) {

	    String payload = mailservice.sendOtp(dto.getEmail(), dto);
	    ResponseStructure structure = responseStructuremapper
	            .mapToResponseStructure(HttpStatus.OK, "OTP_SENT", payload);
	    return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
	
	@PostMapping("/{email}/{otp}")
	@Operation(description = "Validate OTP and save Client")
	public ResponseEntity<ResponseStructure> saveClient(@PathVariable("email")String email, @PathVariable("otp")String otp) {
		String payload= mailservice.validateOtp(email, otp);
		
		ResponseStructure structure=responseStructuremapper.
				mapToResponseStructure(HttpStatus.CREATED,"CLIENT_SAVED",payload);
		
	    return responseEntityMapper.getResponseEntity(structure, HttpStatus.CREATED);
	}
	
	@PutMapping("/update")
	@Operation(description = "Update Client - send OTP to email")
	public ResponseEntity<ResponseStructure> updateClientPre(@RequestBody ClientSaveDto dto) {

	    String payload = mailservice.sendUpdateOtp(dto.getEmail(), dto);

	    ResponseStructure structure = responseStructuremapper
	            .mapToResponseStructure(HttpStatus.OK, "OTP_SENT_FOR_UPDATE", payload);

	    return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
	}

	@PutMapping("/update/{email}/{otp}")
	@Operation(description = "Validate OTP and update Client")
	public ResponseEntity<ResponseStructure> updateClient(@PathVariable("email") String email,
	                                                      @PathVariable("otp") String otp) {

	    String payload = mailservice.validateUpdateOtp(email, otp);

	    ResponseStructure structure = responseStructuremapper
	            .mapToResponseStructure(HttpStatus.OK, "CLIENT_UPDATED", payload);

	    return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
	
	
	
	// ========== SOFT DELETE CLIENT ==========
	
	@DeleteMapping("/{email}")
	@Operation(description = "Soft delete Client by email")
	public ResponseEntity<ResponseStructure> deleteClient(@PathVariable String email) {

	    Client client = ClientRepostiry.findByEmail(email)
	            .orElseThrow(() -> new AddClientException("Client not found"));

	    client.setActive(false);

	    ClientRepostiry.save(client);   // ✅ NOT static call

	    ResponseStructure structure = responseStructuremapper
	            .mapToResponseStructure(HttpStatus.OK, "CLIENT_SOFT_DELETED", email);

	    return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
	
	
	// --------------- Fetch all ACTIVE clients ---------------
    @GetMapping
    @Operation(description = "Get all active clients")
    public ResponseEntity<ResponseStructure> getAllActiveClients() {
        List<Client> payload = ClientRepostiry.findAllByActiveTrue();
        ResponseStructure structure = responseStructuremapper
                .mapToResponseStructure(HttpStatus.OK, "ACTIVE_CLIENTS_LIST", payload);
        return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
    }

    // --------------- Fetch all clients (including inactive) ---------------
    @GetMapping("/all")
    @Operation(description = "Get all clients (including inactive/soft-deleted)")
    public ResponseEntity<ResponseStructure> getAllClients() {
        List<Client> payload = ClientRepostiry.findAll(); // returns all rows
        ResponseStructure structure = responseStructuremapper
                .mapToResponseStructure(HttpStatus.OK, "ALL_CLIENTS_LIST", payload);
        return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
    }


}

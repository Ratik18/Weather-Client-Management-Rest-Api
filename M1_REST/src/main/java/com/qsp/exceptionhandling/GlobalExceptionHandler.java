package com.qsp.exceptionhandling;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.qsp.modelmapper.ResponseEntityMapper;
import com.qsp.modelmapper.ResponseStructuremodelMapper;
import com.qsp.responsedto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@Autowired
	private ResponseStructuremodelMapper responseStructureMapper;
	
	@Autowired
	private ResponseEntityMapper responseEntityMapper;
	
	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<ResponseStructure> handelNoSuchElementException(NoSuchElementException ex) {
		ResponseStructure structure = responseStructureMapper.
				mapToResponseStructure(HttpStatus.NOT_FOUND,"String", ex.getMessage());
		structure.setStatus(false);
		return responseEntityMapper.getResponseEntity(structure, HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(AddClientException.class)
	public ResponseEntity<ResponseStructure> handelAddClientException(AddClientException ex) {
		ResponseStructure structure = responseStructureMapper.
				mapToResponseStructure(HttpStatus.INTERNAL_SERVER_ERROR,"String", ex.getMessage());
		structure.setStatus(false);
		return responseEntityMapper.getResponseEntity(structure, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}

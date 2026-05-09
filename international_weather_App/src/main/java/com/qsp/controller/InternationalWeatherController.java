package com.qsp.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.dto.ResponseStructure;
import com.qsp.dto.WeatherDto;
import com.qsp.modelmapper.ResponseEntityMapper;
import com.qsp.modelmapper.ResponseStructuremodelMapper;
import com.qsp.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class InternationalWeatherController {
	
	@Autowired
	private WeatherService weatherService;
	
	@Autowired
	private ResponseStructuremodelMapper structuremapper;
	
	@Autowired
	private ResponseEntityMapper entityMapper;
	
	@GetMapping("/{city}")
	public ResponseEntity<ResponseStructure> getWeatherByCity(@PathVariable String city){
		WeatherDto dto=weatherService.getSingleWeather(city);
		ResponseStructure structure=structuremapper.
				mapToResponseStructure(HttpStatus.OK, "Single City Weather Data", dto);
		return entityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure> getAllWeather(){
		Map<String, WeatherDto> map=weatherService.getInternationalWeather();
		ResponseStructure structure=structuremapper.
				mapToResponseStructure(HttpStatus.OK, "International Weather Data", map);
		return entityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
}

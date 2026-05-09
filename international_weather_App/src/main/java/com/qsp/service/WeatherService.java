package com.qsp.service;

import java.util.Map;

import com.qsp.dto.WeatherDto;

public interface WeatherService {
	
	WeatherDto getSingleWeather(String cty);
	Map<String, WeatherDto> getInternationalWeather();
	
	
}

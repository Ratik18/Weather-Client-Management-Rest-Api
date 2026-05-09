package com.qsp.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.qsp.dto.WeatherDto;

@Service
public class InternationalWeatherServiceImplimentation implements WeatherService {
	
	@Autowired
	@Qualifier("internatioalWeatherData")
	private Map<String, WeatherDto> internationalWeather;

	@Override
	public WeatherDto getSingleWeather(String cty) {
		cty=cty.toUpperCase();
		WeatherDto response=internationalWeather.get(cty);
		if(response==null) {
			return new WeatherDto(null,cty+"  WEATHER DATA NOT FOUND");
		}
		return response;
	}

	@Override
	public Map<String, WeatherDto> getInternationalWeather() {
		return internationalWeather;
	}

}

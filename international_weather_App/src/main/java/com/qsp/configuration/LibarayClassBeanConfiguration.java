package com.qsp.configuration;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.qsp.dto.WeatherDto;

@Configuration
public class LibarayClassBeanConfiguration {
	
	@Bean("random")
	public Random createRandom() {
		return new Random();
	}
	
	@Bean("internatioalWeatherData")
	public Map<String, WeatherDto> createInternationalWeatherData(){
		return new LinkedHashMap<String,WeatherDto>();
	}
}

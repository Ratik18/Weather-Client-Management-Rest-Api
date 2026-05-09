package com.qsp.modelmapper;

import org.springframework.stereotype.Component;

import com.qsp.entity.WeatherReposrt;
import com.qsp.requestdto.WeatherSaveDto;

@Component
public final class WeatherMapper {
	public WeatherReposrt saveWeatherDTOtoWeather(WeatherSaveDto dto,WeatherReposrt report) {
		report.setCity(dto.getCity());
		report.setTemperature(dto.getTemperature());
		report.setWethertype(dto.getWathertype());
		return report;
	}
	
	public WeatherSaveDto weatherToWeatherSaveDTO(WeatherReposrt weather,WeatherSaveDto dto) {
		dto.setCity(weather.getCity());
		dto.setTemperature(weather.getTemperature());
		dto.setWathertype(weather.getWethertype());
		return dto;
	}
}

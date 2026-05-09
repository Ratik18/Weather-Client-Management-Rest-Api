package com.qsp.service;

import java.util.List;
import java.util.Map;

import com.qsp.entity.WeatherReposrt;
import com.qsp.requestdto.WeatherSaveDto;
import com.qsp.requestdto.weatherReportUpdateDto;

public interface WeatherService {
	String saveCityWeatherInfoService(WeatherSaveDto dto);
	WeatherSaveDto getWeatherByIdService(Integer id);
	List<WeatherReposrt> getAllIndiaWeatherService();
	Map<String, WeatherSaveDto> doUpdateWeatherReport(Integer id, weatherReportUpdateDto reqdto);
	public String deleteWeatherService(Integer id);
	List<WeatherReposrt> getWeatherPageService(Integer pagenumber, Integer pagesize);
}

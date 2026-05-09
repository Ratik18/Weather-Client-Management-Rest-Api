package com.qsp.serviceimplement;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.qsp.entity.WeatherReposrt;
import com.qsp.modelmapper.WeatherMapper;
import com.qsp.repository.WetherRepository;
import com.qsp.requestdto.WeatherSaveDto;
import com.qsp.requestdto.weatherReportUpdateDto;
import com.qsp.service.WeatherService;
import com.qsp.util.CacheUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WeatherServiceImplement implements WeatherService {
	
//	@Autowired
	private final WetherRepository weatherrepo;
	
	private final WeatherMapper weathermapper;
	
	private final CacheUtil cacheutil;

	@Override
	@Transactional
	public String saveCityWeatherInfoService(WeatherSaveDto dto) {
		WeatherReposrt report = weathermapper.saveWeatherDTOtoWeather(dto, new WeatherReposrt());
		report = weatherrepo.save(report);
		return dto.toString()+" report saved with id: "+ report.getId();
	}
	
//-----------------------------------------------------------------------------------------------------	

	@Override
	@Cacheable(value = "fetch", key = "#id")
	public WeatherSaveDto getWeatherByIdService(Integer id) {
//		if(!weatherrepo.existsById(id))
//			return " the given id  not present";
		Optional<WeatherReposrt> report = weatherrepo.findById(id);
		if(report.isEmpty())
			throw new NoSuchElementException(" the given id  not present with id: "+ id);
		WeatherSaveDto response= weathermapper.weatherToWeatherSaveDTO(report.get(),new WeatherSaveDto());
		return response;
	}
	
//------------------------------------------------------------------------------------------------------	

	@Override
	public List<WeatherReposrt> getAllIndiaWeatherService() {
		return weatherrepo.findAll();
	}
	
//-------------------------------------------------------------------------------------------------------	

	@Override
	@Transactional
	public Map<String, WeatherSaveDto> doUpdateWeatherReport(Integer id, weatherReportUpdateDto reqdto) {
		Optional<WeatherReposrt> report = weatherrepo.findById(id);
		if(report.isEmpty())
			throw new NoSuchElementException(" Data not found with id: "+ id);
		WeatherReposrt reportObject = report.get();
		WeatherSaveDto olddata = weathermapper.weatherToWeatherSaveDTO(reportObject, new WeatherSaveDto());
		
		WeatherSaveDto newdata = new WeatherSaveDto(reportObject.getCity(), reqdto.getTemperature(), reqdto.getDescription());
		reportObject.setTemperature(reqdto.getTemperature());
		reportObject.setWethertype(reqdto.getDescription());
		weatherrepo.save(reportObject);
		cacheutil.updateCacheWhileUpdateWeather(id, newdata);
		return Map.of("olddata", olddata, "newdata", newdata);
	}
	
//--------------------------------------------------------------------------------------------------------	

	@Override
	@Transactional
	@CacheEvict(value = "fetch", key = "#id")
	public String deleteWeatherService(Integer id) {
		if(!weatherrepo.existsById(id)) return "data not found with id: " + id;
		weatherrepo.deleteById(id);
		return "Mention data deleted from database";
	}
	
//---------------------------------------------------------------------------------------------------------	

	@Override
	public List<WeatherReposrt> getWeatherPageService(Integer pagenumber, Integer pagesize) {
		Pageable pageable = PageRequest.of(pagenumber, pagesize);
		return weatherrepo.findAll(pageable).getContent();
	}

}

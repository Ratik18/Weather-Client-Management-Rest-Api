package com.qsp.controller;

import java.util.List;
import java.util.Map;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.entity.WeatherReposrt;
import com.qsp.modelmapper.ResponseEntityMapper;
import com.qsp.modelmapper.ResponseStructuremodelMapper;
import com.qsp.requestdto.WeatherSaveDto;
import com.qsp.requestdto.weatherReportUpdateDto;
import com.qsp.responsedto.ResponseStructure;
import com.qsp.service.WeatherService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/weather")
@Tag(name = "/Weather", description = "save,update,remve,delete weather")
public class WeatherController {
	
//	@Autowired
	private final WeatherService weatherService;
	
	private final ResponseStructuremodelMapper responseStructureMapper;
	
	private final ResponseEntityMapper responseEntityMapper;
	
	@PostMapping
	@Operation(description = "post method to save a weather as per city")
	public ResponseEntity<ResponseStructure>  saveWeatherReposrtApi( @RequestBody WeatherSaveDto dto) {
		String serviceResponse= weatherService.saveCityWeatherInfoService(dto);
		ResponseStructure structure = responseStructureMapper
				.mapToResponseStructure(HttpStatus.CREATED,"String", serviceResponse);
		return responseEntityMapper.getResponseEntity(structure, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	@Operation(summary = "get the temperature, type of weather by id" + "pah variable")
	public ResponseEntity<ResponseStructure> getWeatherById( @PathVariable("id") Integer id) {
		WeatherSaveDto serviceResponse= weatherService.getWeatherByIdService(id);
		ResponseStructure structure = responseStructureMapper
				.mapToResponseStructure(HttpStatus.OK,"WeatherSaveDto", serviceResponse);
		return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK);
	}
	
	@GetMapping
	@Operation(summary = "provides all india weather reports")
	public List<WeatherReposrt> getAllWeather() {
		return weatherService.getAllIndiaWeatherService();
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "update weather and show old and new weather data together ")
	public ResponseEntity<ResponseStructure> updateWeather( @PathVariable("id") Integer id, @RequestBody weatherReportUpdateDto dto){
		Map<String, WeatherSaveDto> serviceresponse= weatherService.doUpdateWeatherReport(id, dto);
		ResponseStructure structure = responseStructureMapper
				.mapToResponseStructure(HttpStatus.OK,"object", serviceresponse);
		return responseEntityMapper.getResponseEntity(structure, HttpStatus.OK); 
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "delete data as per given  id")
	public String deleteWeather(@PathVariable("id") Integer id) {
		return weatherService.deleteWeatherService(id);
	}
	
	//pagenation
	
	@GetMapping("/page")
	@Operation(summary = "get groupof data , deafultfirst 50 data")
	public List<WeatherReposrt> getWeatherpage
	(@RequestParam(name="pagenumber",required=false,defaultValue="0") Integer pagenumber,
	 @RequestParam(name="pagesize",required=false,defaultValue="25") Integer pagesize) {
		return weatherService.getWeatherPageService(pagenumber, pagesize);
		
	}
}

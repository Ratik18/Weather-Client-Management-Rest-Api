package com.qsp;

import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.qsp.dto.WeatherDto;
import com.qsp.util.InternationalCity;
import com.qsp.util.WeatherType;

@Component
public class InternationalWeatherRandomDataPrepereRunner implements CommandLineRunner {
	
	@Autowired
	private Random random;
	
	@Autowired
	@Qualifier("internatioalWeatherData")
	private Map<String, WeatherDto> internationalWeatherData;
	
	Set<String> cities = InternationalCity.getCities();

	@Override
	public void run(String... args) throws Exception {
		for(String city:cities) {
			WeatherDto weatherDto = WeatherDto.builder()
					.temperature(random.nextInt(-10,45))
					.type(WeatherType.getWeatherType(random.nextInt(10)))
					.build();
			internationalWeatherData.put(city, weatherDto);
		}
	}

}

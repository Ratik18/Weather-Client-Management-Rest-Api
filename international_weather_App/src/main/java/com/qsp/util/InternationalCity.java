package com.qsp.util;

import java.util.LinkedHashSet;
import java.util.Set;

public enum InternationalCity {
	DELHI, LONDON, WASHINGTON, MELBOURNE, AUKLAND, BRBADOS, TOKYO, BEJING, MOSCOW, KATMANDU,NEWYORK,
	DUBBLIN,PARIS,ROME,VATICAN,MONACO,MADRID,BARSALONA;
	
	public static Set<String> getCities(){
		InternationalCity[] cities = InternationalCity.values();
		Set<String> cityNames= new LinkedHashSet<String>();
		for(InternationalCity city:cities) {
			cityNames.add(city.name());
		}
		return cityNames;
	}
}

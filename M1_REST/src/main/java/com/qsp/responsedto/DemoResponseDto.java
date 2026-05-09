package com.qsp.responsedto;

import java.util.Collection;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class DemoResponseDto {
	int data;
	String stringdata;
	Collection<Integer> collectiondata;
	Map<String, String> mapdata;
}

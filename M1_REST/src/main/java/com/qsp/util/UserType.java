package com.qsp.util;

public enum UserType {
	GO,PRO,MAX;
	public static UserType getUserType(int ordinal) {
		switch(ordinal) {
		case 1:
			return PRO;
			case 2:
				return MAX;
				default:
					return GO;
		}
	}
	
	public static String[] getAllTypes() {
		return new String[] {GO.name(),PRO.name(),MAX.name()};
	}
}

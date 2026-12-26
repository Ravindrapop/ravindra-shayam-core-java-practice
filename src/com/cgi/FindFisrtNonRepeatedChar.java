package com.cgi;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class FindFisrtNonRepeatedChar {

	public static void main(String[] args) {
		 String str="programming";
	        Character nrc=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.counting()))
	            .entrySet().stream().filter(e->e.getValue()==1)
	            .reduce((first,last)->last).map(e->e.getKey()).get();
	        System.out.println(nrc);
	}

}

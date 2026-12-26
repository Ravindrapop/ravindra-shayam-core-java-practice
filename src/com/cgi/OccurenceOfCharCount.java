package com.cgi;

import java.util.Map;
import java.util.stream.Collectors;

public class OccurenceOfCharCount {

	public static void main(String[] args) {
		String s="programming";
		Map<Character,Long> countChar=s.chars().mapToObj(c->(char)c).
				collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(countChar);
	}

}

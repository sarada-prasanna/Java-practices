package org.com;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Test {
	public static void main(String[] args) {
		Date date = new Date();
		System.out.println(date);
		System.out.println("----------------");
		System.out.println(date.toGMTString());
		System.out.println(date.toLocaleString());
		System.out.println(date.toString());
		System.out.println(date.toInstant());
		System.out.println(date.getTimezoneOffset());
		System.out.println(date.compareTo(new Date()));
		System.out.println(
				date.getDate()+" :"+
				date.getDay()+" : "+
				date.getHours()+" : "+
				date.getMinutes()+" : "+
				date.getMonth()+" : "+
				date.getSeconds()+" : "+
				date.getTime()+" : "+
				date.getYear());
		
		SimpleDateFormat dateFormat = new SimpleDateFormat("E yyyy.MM.dd 'at' hh:mm:ss a zzz");
		System.out.println(dateFormat.format(date));
	}	
}

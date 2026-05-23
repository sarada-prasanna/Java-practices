package com.org;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyInfo{
	String author();
	String date();
}
class D{
	@MyInfo(author = "sarada",date = "2025")
	public void display() {
		System.out.println("Hello");
	}
}
public class Demo {
	public static void main(String[] args) throws Exception {
		Method method = D.class.getMethod("display");
		MyInfo info =  method.getAnnotation(MyInfo.class);
		System.out.println(info.author());
		System.out.println(info.date());
	}
}

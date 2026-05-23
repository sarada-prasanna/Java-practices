package com.org;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonDeserializeDemo {
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		Customer value = mapper.readValue(new File("D:\\JAVA\\JSON_JAVA\\src\\main\\resources\\customer.json"), Customer.class);
		String json1 = mapper.writerWithDefaultPrettyPrinter() .writeValueAsString(value);
		System.out.println(json1);
	}
}

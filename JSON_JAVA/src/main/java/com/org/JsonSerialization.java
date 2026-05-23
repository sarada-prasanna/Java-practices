package com.org;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonSerialization {
	public static void main(String[] args) throws IOException {
		Product product = new Product();
		product.setItem("mobile phone");
		product.setPrice(50000);
		
		Order order = new Order();
		order.setOid(12345);
		order.setName("mobile");
		order.setDelivered(true);
		order.setDesc("good");
		order.setProduct(product);
		
		Customer customer = new Customer();
		customer.setFname("sarada");
		customer.setLname("gudu");
		customer.setAddress("bbsr");
		customer.setOrder(order);
		
		ObjectMapper mapper = new ObjectMapper();
		String json1 = mapper.writerWithDefaultPrettyPrinter() .writeValueAsString(customer);
		System.out.println(json1);
		mapper.writerWithDefaultPrettyPrinter() .writeValue(new File("D:\\JAVA\\JSON_JAVA\\src\\main\\resources\\customer.json"), customer);
	}
}

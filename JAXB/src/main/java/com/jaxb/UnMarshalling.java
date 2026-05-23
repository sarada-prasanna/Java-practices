package com.jaxb;

import java.io.StringReader;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

public class UnMarshalling {
	public static void main(String[] args) {
		try{
			String xml = "<user>\r\n"
					+ "    <firstName>sarada</firstName>\r\n"
					+ "    <lastName>gudu</lastName>\r\n"
					+ "</user>";
			JAXBContext context = JAXBContext.newInstance(User.class);
			Unmarshaller unmarshaller = context.createUnmarshaller();
			
			User user = (User) unmarshaller.unmarshal(new StringReader(xml));
			System.out.println(user);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

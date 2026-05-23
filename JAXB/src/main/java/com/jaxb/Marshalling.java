package com.jaxb;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

public class Marshalling {
	public static void main(String[] args) {
		try{
			JAXBContext context = JAXBContext.newInstance(User.class);
			Marshaller marshaller = context.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			
			User user = new User("sarada","gudu");
			marshaller.marshal(user, System.out);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

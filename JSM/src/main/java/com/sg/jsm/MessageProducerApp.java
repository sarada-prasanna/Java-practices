package com.sg.jsm;


import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.activemq.ActiveMQConnectionFactory;

import jakarta.jms.Connection;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.DeliveryMode;
import jakarta.jms.Destination;
import jakarta.jms.MessageProducer;
import jakarta.jms.Session;
import jakarta.jms.TextMessage;

public class MessageProducerApp {
	public static void main(String[] args) throws Exception{
		Logger.getLogger("").setLevel(Level.WARNING);
		ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
		Connection connection = factory.createConnection();
		connection.start();
		
		Session session = connection.createSession(false,Session.AUTO_ACKNOWLEDGE);
		Destination destination = session.createQueue("chat.queue");
		
		MessageProducer producer = session.createProducer(destination);
		producer.setDeliveryMode(DeliveryMode.NON_PERSISTENT);
		
		String text = "Helllo THis is a jms message";
		
		TextMessage message = session.createTextMessage(text);
		producer.send(message);
		
		System.out.println("Sent : "+text);
		session.close();
		connection.close();
	}
}

package com.sg.jsm;

import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.activemq.ActiveMQConnectionFactory;

import jakarta.jms.Connection;
import jakarta.jms.ConnectionFactory;
import jakarta.jms.Destination;
import jakarta.jms.Message;
import jakarta.jms.MessageConsumer;
import jakarta.jms.Session;
import jakarta.jms.TextMessage;

public class MessageConsumerApp {
	public static void main(String[] args) throws Exception{
		
		Logger.getLogger("").setLevel(Level.WARNING);
		
		ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
		Connection connection = factory.createConnection();
		connection.start();
		
		Session session = connection.createSession(false,Session.AUTO_ACKNOWLEDGE);
		Destination destination = session.createQueue("chat.queue");
		
		MessageConsumer consumer = session.createConsumer(destination);
		Message message = consumer.receive();
		if(message instanceof TextMessage) {
			TextMessage textMessage = (TextMessage) message;
			System.out.println("Recived : "+textMessage.getText());
		}
		session.close();
		connection.close();
	}
}

package UDP.SOCKET;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Client {
	public static void main(String[] args) throws IOException {
		DatagramSocket datagramSocket = new DatagramSocket();
		
		String message = "hello from so and so...";
		byte[] data = message.getBytes();
		
		DatagramPacket packet = new DatagramPacket(data, data.length,InetAddress.getLocalHost(),8989);
		datagramSocket.send(packet);
		datagramSocket.close();
	}
}

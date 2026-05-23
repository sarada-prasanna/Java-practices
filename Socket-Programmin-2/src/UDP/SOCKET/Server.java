package UDP.SOCKET;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class Server {
	public static void main(String[] args) throws IOException {
		DatagramSocket datagramSocket = new DatagramSocket(8989);
		DatagramPacket datagramPacket = new DatagramPacket(new byte[1000], 1000);
		
		datagramSocket.receive(datagramPacket);
		
		System.out.println(new String(datagramPacket.getData()));
		System.out.println("Obtained from IP : "+datagramPacket.getAddress());
		System.out.println("Obtained from Port : "+datagramPacket.getPort());
		
		datagramSocket.close();
		
	}
}

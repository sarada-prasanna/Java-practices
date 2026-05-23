package pack;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class Test {
	public static void main(String[] args) throws UnknownHostException {
		InetAddress localIP = InetAddress.getLocalHost();
        System.out.println("Local IP Address: " + localIP.getHostAddress());
	}
}

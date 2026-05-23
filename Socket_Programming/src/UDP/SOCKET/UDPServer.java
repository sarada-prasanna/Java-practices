package UDP.SOCKET;
import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(4000);
        byte[] buffer = new byte[1024];

        System.out.println("UDP server listening on port 4000...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            String msg = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Received: " + msg);

            String reply = "Echo: " + msg;
            byte[] response = reply.getBytes();

            DatagramPacket responsePacket = new DatagramPacket(
                response, response.length, packet.getAddress(), packet.getPort()
            );
            socket.send(responsePacket);
        }
    }
}

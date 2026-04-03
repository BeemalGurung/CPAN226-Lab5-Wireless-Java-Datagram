import java.net.*;
import java.util.Scanner;

public class EchoServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(5000);
        byte[] buffer = new byte[1024];

        System.out.println("Quote Proxy Server is listening on port 5000...");

        while (true) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            System.out.println("Request received from: " +
                    packet.getAddress() + ":" + packet.getPort());

            Scanner s = new Scanner(
                    new URL("https://zenquotes.io/api/random").openStream()
            );
            String webData = s.useDelimiter("\\A").next();
            s.close();

            byte[] responseData = webData.getBytes();

            DatagramPacket responsePacket = new DatagramPacket(
                    responseData,
                    responseData.length,
                    packet.getAddress(),
                    packet.getPort()
            );

            socket.send(responsePacket);
            System.out.println("Quote sent back to client.");
        }
    }
}
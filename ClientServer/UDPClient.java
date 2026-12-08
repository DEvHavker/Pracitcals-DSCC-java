package ClientServer;
import java.net.*;
import java.io.*;
import java.util.*;

public class UDPClient {
    static void main(){
        String serverAddress = "localhost";
        int serverPort = 9876;   
        DatagramSocket socket = null;
        Scanner scanner = new Scanner(System.in);
        try{
            socket = new DatagramSocket();
            InetAddress serverInetAddress = InetAddress.getByName(serverAddress);
            IO.println("Enter operation (add, subtract, multiply, divide) or 'exit' to quit:");
            String operation = scanner.nextLine();

            IO.println("Enter first number:");
            int a = scanner.nextInt();
            IO.println("Enter second number:");
            int b = scanner.nextInt();
            scanner.nextLine(); // consume the newline character

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            DataOutputStream dos = new DataOutputStream(baos);
            dos.writeUTF(operation);
            dos.writeInt(a);
            dos.writeInt(b);
            byte[] sendData = baos.toByteArray();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, serverInetAddress, serverPort);
            socket.send(sendPacket);

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);
            ByteArrayInputStream bais = new ByteArrayInputStream(receivePacket.getData(), 0, receivePacket.getLength());
            DataInputStream dis = new DataInputStream(bais);
            String response = dis.readUTF();
            IO.println("Response from server: " + response);
        }catch(Exception e){
            IO.println(e);
        }finally{
            if(socket != null && !socket.isClosed()){ 
                socket.close();
            }
            scanner.close();
        }
    }
}

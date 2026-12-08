package ClientServer;
import java.net.*;
import java.io.*;


public class UDPServer {
    static void main() {
        int port = 9876;
        DatagramSocket socket = null;
        try{
            socket = new DatagramSocket(port);
            IO.println("Server is running on port " + port);
            IO.print("Waiting for client....");
            byte[] receiveData = new byte[1024];
            while(true){
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                socket.receive(receivePacket);
                ByteArrayInputStream bais = new ByteArrayInputStream(receivePacket.getData(),0,receivePacket.getLength());
                DataInputStream dis = new DataInputStream(bais);
                String operation = dis.readUTF();
                int a = dis.readInt();
                int b = dis.readInt();
                
                IO.println("Received request: " + operation + " " + a + " " + b);
                String response = "";
                switch(operation){
                    case "add":
                        response = String.valueOf(a + b);
                        break;
                    case "subtract":
                        response = String.valueOf(a - b);
                        break;
                    case "multiply":
                        response = String.valueOf(a * b);
                        break;
                    case "divide":
                        if(b != 0){
                            response = String.valueOf(a / b);
                        }else{
                            response = "Error: Division by zero";
                        }
                        break;
                    default:
                        response = "Error: Unknown operation";
                }
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                DataOutputStream dos = new DataOutputStream(baos);
                dos.writeUTF(response);
                byte[] sendData = baos.toByteArray();
                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
                socket.send(sendPacket);

                IO.println("Response sent: " + response);
            }
        }catch(Exception e){
            IO.println(e);
        }finally{
            if(socket != null && !socket.isClosed()){
                socket.close();
            }
        }
    }
}

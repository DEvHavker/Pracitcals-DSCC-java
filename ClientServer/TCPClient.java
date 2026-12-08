package ClientServer;
import java.io.*;
import java.net.*;
import java.util.Scanner;


public class TCPClient {
    Socket socket;
    DataInputStream in;
    DataOutputStream out;

    public TCPClient(String address, int port){
        try{
            socket = new Socket(address, port);
            IO.println("Connected to server: " + address + ":" + port);
            in = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
            out = new DataOutputStream(socket.getOutputStream());

            Scanner scanner = new Scanner(System.in);
            IO.print("Enter operation (add, subtract, multiply, divide): ");
            String operation = scanner.nextLine();

            IO.print("Enter first number: ");
            int a = scanner.nextInt();
            IO.print("Enter second number: ");
            int b = scanner.nextInt();

            out.writeUTF(operation);
            out.writeInt(a);
            out.writeInt(b);

            IO.println("Request sent to server: " + operation + " " + a + " " + b);
            String response = in.readUTF();
            IO.println("Response from server: " + response);          
            
            scanner.close();
        }catch(IOException e){
            IO.println("Error: " + e.getMessage());
        }
        
    }

    public static void main(String[] args) {
        TCPClient client = new TCPClient("localhost", 5001);
    }

}

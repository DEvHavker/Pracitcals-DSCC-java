package ClientServer;
import java.net.*;
import java.io.*;

public class TCPServer {
    private Socket socket;
    private ServerSocket server;
    private DataInputStream in;
    private DataOutputStream out;

    public TCPServer(int port){
        try{
            server = new ServerSocket(port);
            IO.println("Server started on port: " + port);
            IO.println("Waiting for a client ...");
            socket = server.accept();
            IO.println("Client accepted: " + socket.getInetAddress().getHostAddress());
            in = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
            out = new DataOutputStream(socket.getOutputStream());

            String operation = in.readUTF();
            int a = in.readInt();
            int b = in.readInt();
            int result = 0;

            IO.println("Operation: " + operation + ", a: " + a + ", b: " + b);
            switch (operation) {
                case "add":
                    result = a + b;
                    out.writeUTF(Integer.toString(result));
                    break;
                case "subtract":
                    result = a - b;
                    out.writeUTF(Integer.toString(result));
                    break;
                case "multiply":
                    result = a * b;
                    out.writeUTF(Integer.toString(result));
                    break;
                case "divide":
                    if (b != 0) {
                        result = a / b;
                        out.writeUTF(Integer.toString(result));
                    } else {
                        out.writeUTF("Error: Division by zero");
                    }
                    break;
                default:
                    out.writeUTF("Error: Unknown operation");
            }

            IO.println("Response sent to client: " + result);
        }catch(IOException e){
            IO.println("Error: " + e.getMessage());
        }
    }
    static void main(){
        TCPServer server = new TCPServer(5001);
    }
}



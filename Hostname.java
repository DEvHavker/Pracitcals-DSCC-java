import java.net.*;
import java.util.*;

public class Hostname {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a hostname: ");

        try{
            String hostname = scanner.nextLine();
            InetAddress address = InetAddress.getByName(hostname);
            System.out.println("IP Address: " + address.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println("Hostname not found: " + e.getMessage());
        }
        scanner.close();
    }
}

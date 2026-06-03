import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Send {
    public static void main(String[] args) throws IOException {
        DatagramSocket ds=new DatagramSocket();
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入奴想说的话：");
        while(true){
            String line=sc.nextLine();
            if("886".equals(line)){
                break;
            }
            byte[]b=line.getBytes();
            InetAddress address=InetAddress.getByName("");
            int port=10086;
            DatagramPacket dp=new DatagramPacket(b,b.length,address,port);
            ds.send(dp);
        }
     ds.close();
    }
}

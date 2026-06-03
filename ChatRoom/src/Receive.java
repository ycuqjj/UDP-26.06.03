import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Receive {
    public static void main(String[] args) throws IOException {

        DatagramSocket ds=new DatagramSocket(10086);
        byte[]b=new byte[1024];
        DatagramPacket dp=new DatagramPacket(b,b.length);
        while (true) {
            ds.receive(dp);
            int len=dp.getLength();
            byte[]b1=dp.getData();


            System.out.println("端口为"+dp.getPort()+"IP设备"+dp.getAddress());
            System.out.println(new String(b1,0,len));
        }
    }
}
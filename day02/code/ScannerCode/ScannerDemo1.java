// 1. 导包，也就是找到Scanner这个类在哪
import java.util.Scanner;

public class ScannerDemo1 {
    public static void main(String[] args) {
        // 2. 创建Scanner对象，System.in表示从键盘输入
        Scanner sc = new Scanner(System.in);
        // 3. 接收数据，并且把数据转换为int类型
        System.out.println("输入一个数字：");
        int i =  sc.nextInt();
        System.out.println("你输入的值是：" + i);
    }
}
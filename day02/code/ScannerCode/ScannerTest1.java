import java.util.Scanner;

public class ScannerTest1 {
    public static void main(String[] args) {
        // 练习：输入两个整数，计算它们的和，并输出结果
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个整数：");
        int num1 = sc.nextInt();
        System.out.println("请输入第二个整数：");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        System.out.println("两个整数的和是：" + sum);
    }
}
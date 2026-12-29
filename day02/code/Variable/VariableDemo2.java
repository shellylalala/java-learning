public class VariableDemo2 {
    public static void main(String[] args) {
        // 1. 基本用法
        int a = 10;
        System.out.println("a = " + a);

        // 2. 变量参与计算
        int c = 5;
        int b = 3;
        System.out.println("c + b = " + (c + b));

        // 3. 修改变量的值
        a = 20;
        System.out.println("修改后的 a = " + a);

        // 一条语句中可以定义多个变量
        int d = 10, e = 20, f = 30;
        System.out.println("d = " + d + ", e = " + e + ", f = " + f);

        // 变量必须先定义再赋值
        int g;
        g = 100;
        // 建议，直接赋值，不要把定义和赋值分开
        System.out.println("g = " + g);
    }
}
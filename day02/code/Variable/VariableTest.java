public class VariableTest {
    public static void main(String[] args) {
        int count = 0;
        // 上去一位乘客，没有下来乘客。
        count += 1;
        // 上去两位乘客，下来一位乘客。
        count = count + 2 - 1;
        // 上去两位乘客，下来一位乘客。
        count = count + 2 - 1;
        // 没有上去乘客，下来一位乘客。
        count -= 1;
        // 上去一位乘客，没有下来乘客。
        count += 1;
        System.out.println("当前车厢人数为：" + count);
    }
}
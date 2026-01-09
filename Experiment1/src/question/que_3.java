package question;


public class que_3 {
    public static void main(String[] args) {
        int count = 0; // 记录当前输出的素数个数

        for (int num = 2; num <= 20000; num++) {
            if (isPrime(num)) { // 调用函数来判断当前值是否为素数
                System.out.printf("%-5d", num); // 这里使用格式化输出让每个素数占5个字符宽度，以此替换空格使输出更加美观
                count++;

                // 每输出5个素数换行
                if (count % 5 == 0) {
                    System.out.println();
                }
            }
        }
    }

    public static boolean isPrime(int num) { // 判断素数函数
        if (num < 2) return false; // 特判（0和1不是素数）
        for (int i = 2; i <= Math.sqrt(num); i++) { // 常规判断素数方法
            if (num % i == 0) {
                return false; // 如果能被i整除，则num不是素数
            }
        }
        return true; // 否则，num是素数
    }
}

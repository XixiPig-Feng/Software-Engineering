package question;

import java.util.Arrays;

/**
 * @author : z
 * @version :要求：输出1~20000内的所有素数，按每行5个打印出来，并分析程序中最费时的函数是什么， 如何改进？
 *  最耗时的函数是 isPrime(int num) 方法，可以用埃氏筛等算法改进。
 * @fileName : question.que_3
 * @description :
 * @since : 2024/9/12:15:00
 **/
public class que_3plus {
    public static void main(String[] args) {
        int limit = 20000;
        boolean[] isPrime = sieveOfEratosthenes(limit);

        int count = 0; // 记录当前输出的素数个数

        for (int num = 2; num <= limit; num++) {
            if (isPrime[num]) { // 使用筛选结果判断素数
                System.out.printf("%-5d", num);
                count++;

                // 每输出5个素数换行
                if (count % 5 == 0) {
                    System.out.println();
                }
            }
        }
    }

    public static boolean[] sieveOfEratosthenes(int limit) {
        boolean[] isPrime = new boolean[limit + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false; // 0和1不是素数

        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false; // 标记合数
                }
            }
        }
        return isPrime;
    }
}
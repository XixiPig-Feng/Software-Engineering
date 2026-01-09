package question;

import java.util.Scanner;


public class que_2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // 获取用户输入
        System.out.println("请输入整数数组：");

        String input = scanner.nextLine(); // 获取字符串
        String[] inputArray = input.split(" "); // 以空格来分割字符串为数组

        int[] nums = new int[inputArray.length]; // 初始化整数数组

        for (int i = 0; i < inputArray.length; i++) { // 将字符串变为整数存入数组
            nums[i] = Integer.parseInt(inputArray[i]);
        }

        int result = maxSubArraySum(nums); // 调用函数求最大子数组之和
        System.out.println("最大子数组之和为: " + result);
    }

    public static int maxSubArraySum(int[] nums) { // 求数组最大子数组函数
        int maxSum = nums[0];
        int result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            result = Math.max(nums[i], result + nums[i]);
            maxSum = Math.max(maxSum, result);
        }
        return maxSum;
    }
}

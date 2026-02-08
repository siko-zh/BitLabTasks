package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int temp = 0;
        int start = 0;
        int end = 0;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
            if(nums[i] == 0) {
                temp = end;
                start = temp;
                end = i;
            }
        }
        for (int i = start; i < end; i++) {
            sum += nums[i];
        }
        System.out.println(sum);
    }
}
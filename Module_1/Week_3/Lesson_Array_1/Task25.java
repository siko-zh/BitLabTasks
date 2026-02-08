package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }

        int m = sc.nextInt();

        for (int i = 0; i < nums.length; i++) {
            if(m < nums[i]) {
                sum += nums[i];
                count++;
            }
        }
        System.out.println((float) sum / count);

    }
}
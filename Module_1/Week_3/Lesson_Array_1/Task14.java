package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int sum = 0;
        int count = 0;
        float avg = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            count++;
        }
        avg = (float) sum / count;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] > avg) {
                System.out.print(nums[i] + " ");
            }
        }
    }
}
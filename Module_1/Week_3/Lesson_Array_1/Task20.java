package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int index = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] > max) {
                max = nums[i];
                index = i;
            }
        }

        System.out.print(max + " " + index);
    }
}
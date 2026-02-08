package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int sum = 0;
        int count = 0;
        int indexMax = 0;
        int indexMin = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        int max = nums[0];
        int min = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] > max) {
                max = nums[i];
                indexMax = i;
            }
            if(nums[i] < min) {
                min = nums[i];
                indexMin = i;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if(i != indexMax && i != indexMin) {
                sum += nums[i];
                count++;
            }
        }
        System.out.println(sum);
        System.out.println((float) sum / count);
    }
}
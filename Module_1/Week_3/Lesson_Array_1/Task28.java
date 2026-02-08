package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
            if(nums[i] % 2 == 0) {
                count++;
            }
        }

        int[] numsCopy = new int[count];
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] % 2 == 0) {
                numsCopy[k] = nums[i];
                k++;
            }
        }

        for (int i = 0; i < numsCopy.length; i++) {
            System.out.print(numsCopy[i] + " ");
        }
    }
}
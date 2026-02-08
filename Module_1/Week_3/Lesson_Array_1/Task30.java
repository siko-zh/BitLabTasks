package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        boolean check = true;


        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        int k = 1;
        for (int i = 0; i < nums.length; i++) {
            if(k >= nums.length) {
                break;
            }
            if((nums[i] > 0 && nums[k] < 0) || (nums[i] < 0 && nums[k] > 0)) {
                check = true;
                k++;
            } else {
                check = false;
                break;
            }
        }
        if(check) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
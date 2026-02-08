package Module_1.Week_3.Lesson_Array_1;

import java.util.Scanner;

public class Task24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }
        int indexM = -1;
        int m = sc.nextInt();
        for (int i = 0; i < nums.length; i++) {
            if(m == nums[i]) {
                indexM = i;
            }
        }
        if(indexM != -1) {
            System.out.println("YES");
            System.out.println(indexM);
        } else {
            System.out.println("NO");
        }
    }
}
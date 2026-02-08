package Module_1.Week_4;

import java.util.Scanner;

public class Task20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        text = text.trim();
        int result = 0;
        String[] nums = text.split(" ");
        if(text.contains("+")) {
            result = Integer.parseInt(nums[0]) + Integer.parseInt(nums[2]);
        } else if (text.contains("-")) {
            result = Integer.parseInt(nums[0]) - Integer.parseInt(nums[2]);
        } else if (text.contains("*")) {
            result = Integer.parseInt(nums[0]) * Integer.parseInt(nums[2]);
        } else if (text.contains("/")) {
            result = Integer.parseInt(nums[0]) / Integer.parseInt(nums[2]);
        }


        System.out.println(result);
    }
}
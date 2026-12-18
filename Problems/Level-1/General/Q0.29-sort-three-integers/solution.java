/**
 * Problem: Q0.29 - Sort Three Integers
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] nums = new int [3];
      for (int i=0; i<3; i++){
        nums[i] = sc.nextInt();
      }
      Arrays.sort(nums);
      System.out.println(nums[0] + " " + nums[1] + " " + nums[2]);
      sc.close();
    }
}

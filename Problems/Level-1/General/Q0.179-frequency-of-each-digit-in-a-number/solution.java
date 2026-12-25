/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
      int freq [] = new int[10];
      if(num == 0)
        {
          freq[0] =1;
        }

      while(num > 0)
        {
          int digit = num % 10;
          freq[digit]++;
          num=num / 10;
        }
      for(int i=0; i<10; i++)
        {
          System.out.println(i+ " " +":"+ " "+freq[i]);
         }
         sc.close() ;
    }
}

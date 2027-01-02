/**
 * Problem: Q0.207 - Check Trimorphic Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
      for(int num=1; num<=n; num++)
        {
          int temp=num;
          int digits=String.valueOf(num).length();
          int sum=0;
          while(temp > 0)
            {
              int d= temp % 10;
              sum += Math.pow(d,digits);
              digits--;
              temp /= 10;
              }
          if(sum == num)
            {
              System.out.print(num +" ");
              }
          }
    }
}

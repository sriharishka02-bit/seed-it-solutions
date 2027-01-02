/**
 * Problem: Q0.290 - Armstrong Number Check
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-02
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int digits=0;
        int sum=0;

        int t=n;
      while(t>0)
        {
          digits++;
          t=t/10;
        }
        t=n;
      while(t>0)
        {
          int digit= t % 10;
          int power =1;
          for(int i=0; i<digits; i++)
            {
              power *= digit;
              }
          sum+=power;
          t=t/10;
          }
          if(sum==temp)
           {
             System.out.println("Yes");
             } else
            {
              System.out.println("No");
              }
          sc.close();
    }
}

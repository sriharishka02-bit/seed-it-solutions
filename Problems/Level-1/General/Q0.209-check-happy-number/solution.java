/**
 * Problem: Q0.209 - Check Happy Number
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
        long n=sc.nextLong();
        boolean flag= false;
      for(long i=0; i*i<=n; i++)
        {
          if(i*(i+1)==n)
            {
              flag=true;
              break;
              }
          }
      if(flag)
        System.out.println("YES");
      else
        System.out.println("NO");
    }
}

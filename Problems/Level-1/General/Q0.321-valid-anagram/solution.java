/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();
        String t=sc.next();
      StringBuilder sb=new StringBuilder (t);
      if(s.length()!=t.length())
        {
          System.out.println("false");
          }
      else
        {
          int count=0;
          for(int i=0;i<s.length(); i++)
            {
              int index=sb.indexOf(""+s.charAt(i));
              if(index!=-1)
                {
                  sb.deleteCharAt(index);
                  count++;    
                  }
              }
          if(count==s.length())
            System.out.println("true");
          else
            System.out.println("false");
          }
    }
}

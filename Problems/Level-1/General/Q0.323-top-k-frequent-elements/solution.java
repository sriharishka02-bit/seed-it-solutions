/**
 * Problem: Q0.323 - Top K Frequent Elements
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
        int n=sc.nextInt();
        int[] a=new int [n];
        int[] f=new int[n];
      for(int i=0; i<n; i++)
        a[i]=sc.nextInt();
      int k=sc.nextInt();
      for(int i=0; i<n; i++)
        {
          f[i]=0;
          for(int j=0; j<n; j++)
            {
              if(a[i]==a[j])
                f[i]++;    
              }
          }
      StringBuilder sb=new StringBuilder();
      for(int i=0; i<k; i++)
        {
          int max=0;
          int pos=-1;
          for(int j=0; j<n; j++)
            {
              if(f[j]>max)
                {
                  max=f[j];
                  pos=j;
                  }
              }
          if(pos!=-1)
            {
              sb.append(a[pos]).append(" ");
                for(int j=0; j<n; j++)
                if(a[j]==a[pos])
                  f[j]=0;
                  
              }
          }
      System.out.println(sb);
    }
}

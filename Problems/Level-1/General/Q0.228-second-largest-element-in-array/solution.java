/**
 * Problem: Q0.228 - Second Largest Element in Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2027-01-01
 * Language: java
 */

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
      for(int i=0; i<n; i++)
        {
          a[i]=sc.nextInt();
        }
        Arrays.sort(a);
        System.out.println(a[n-2]);
    }
}

/**
 * Problem: Q0.177 - Print First and Last Digits of a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n =sc.next();
      char first = n.charAt(0);
      char last = n.charAt(n.length()-1);
      System.out.println(first +" "+last);
      sc.close();
    }
}

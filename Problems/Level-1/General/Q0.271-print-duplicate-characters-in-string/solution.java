/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str=sc.nextLine().toLowerCase();
      LinkedHashMap<Character,Integer>map=new LinkedHashMap<>();
      for(int i=0;i<str.length();i++)
        {
          char ch=str.charAt(i);
          if(ch== ' ')
            {
              continue;
              }
          if(map.containsKey(ch))
          {
            map.put(ch, map.get(ch)+1);
          }
          else
          {
            map.put(ch,1);
          }
            
        }
      for(char ch:map.keySet())
        {
          if(map.get(ch)>1)
            {
              System.out.print(ch + " ");
              }
          }
      sc.close();
    }
}

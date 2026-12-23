/**
 * Problem: Q0.152 - Average of Array Elements
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: c
 */

#include <stdio.h>

int main() {
  
    int n;
    long long x, sum=0;
  
    scanf("%d",&n);
  
    for(int i=0;i<n;i++)
      {
        scanf("%lld",&x);
        sum += x;
      }
  printf("%lld\n",sum/n);
    return 0;
}

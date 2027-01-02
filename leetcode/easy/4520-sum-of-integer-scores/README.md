# Q1. Sum of Integer Scores

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array of integers `nums`.

To find the **score** of an integer, add up each digit every time it appears, but only for digits that appear **at least** twice. If no digit appears **at least** twice, the score is 0.

Return the sum of the scores of all integers in `nums`.

 

Original
Java
 **Example 1:** 

 **Input:** nums = [121,345,777]

 **Output:** 23

 **Explanation:** 

- For 121, digit 1 appears twice, so its score is `1 + 1 = 2`.
- For 345, no digit appears at least twice, so its score is 0.
- For 777, digit 7 appears three times, so its score is `7 + 7 + 7 = 21`.

The total score is `2 + 0 + 21 = 23`.

 **Example 2:** 

 **Input:** nums = [100,2112]

 **Output:** 6

 **Explanation:** 

- For 100, digit 0 appears twice, so its score is `0 + 0 = 0`.
- For 2112, digits 1 and 2 each appear twice, so its score is `1 + 1 + 2 + 2 = 6`.

The total score is `0 + 6 = 6`.

 

 **Constraints:** 

- `1 <= nums.length <= 100`
- `1 <= nums[i] <= 10​​​​​​​9`

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 50.00%)  
**Memory:** 46.4 MB  
**Submitted:** 2027-01-02T15:23:40.387Z  

```java
class Solution {
    public int scoresSum(int[] nums) {
        int c = 0; // total score (your original accumulator)

        for (int i = 0; i < nums.length; i++) {
            int[] freq = new int[10];
            int cur = nums[i];

            // Fix 1: use cur > 0 (not nums[i] < 0)
            while (cur > 0) {
                int rem = cur % 10;
                freq[rem]++;
                cur /= 10;
            }

            // Add d * freq[d] for digits appearing at least twice
            for (int d = 0; d < 10; d++) {
                if (freq[d] >= 2) {
                    c += d * freq[d];
                }
            }
        }

        return c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sum-of-integer-scores/)
# Max Consecutive Ones

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary array `nums`, return *the maximum number of consecutive* `1` *'s in the array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

```

 **Example 2:** 

```
Input: nums = [1,0,1,1,0,1]
Output: 2

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `nums[i]` is either `0` or `1`.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 62.70%)  
**Memory:** 51.7 MB (beats 88.44%)  
**Submitted:** 2026-12-25T16:52:48.655Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlength=0;
        
            int z=0;
            for(int j=0;j<nums.length;j++){
                if(nums[j]==1){
                    z++;
                    maxlength=Math.max(maxlength,z);
                }
                else{
                    z=0;
                }

            
        }
        return maxlength;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)
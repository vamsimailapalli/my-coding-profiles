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
**Runtime:** 0 ms  
**Memory:** 41.1 MB  
**Submitted:** 2026-12-25T16:51:55.675Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxlength=0;
        for(int i=0;i<nums.length;i++){
            int z=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==1){
                    z++;
                    maxlength=Math.max(maxlength,j-i+1);
                }
                else{
                    break;
                }

            }
        }
        return maxlength;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)
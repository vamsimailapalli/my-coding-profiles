# Max Consecutive Ones III

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary array `nums` and an integer `k`, return *the maximum number of consecutive* `1` *'s in the array if you can flip at most* `k` `0`'s.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
```

 **Example 2:** 

```
Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `nums[i]` is either 0 or 1.
- `0 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.5 MB  
**Submitted:** 2026-12-25T17:01:16.469Z  

```java
class Solution {
    public int longestOnes(int[] nums, int k) {
        int maxlength=0,z=0;
        for(int i=0;i<nums.length;i++){
            z=0;
            for(int j=i;j<nums.length;j++){
                if(nums[j]==0){
                    z++;
                }
                if(z<=k){
                    maxlength=Math.max(maxlength,j-i+1);
                }
            }
        }
        return maxlength;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones-iii/)
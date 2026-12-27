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
**Runtime:** 4 ms (beats 81.74%)  
**Memory:** 54.5 MB (beats 79.74%)  
**Submitted:** 2026-12-27T05:55:02.641Z  

```java
class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length,l=0,r=0,z=0;
        int maxlength=0;
        while(r<n){
            if(nums[r]==0){
                z++;
            }
            while(z>k){
                if(nums[l]==0){
                    z--;
                }
                l++;
            }
            if(z<=k){
                maxlength=Math.max(maxlength,r-l+1);
            }
            r++;
        }
        return maxlength;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones-iii/)
# Subarrays with K Different Integers

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an integer array `nums` and an integer `k`, return *the number of **good subarrays** of* `nums`.

A **good array** is an array where the number of different integers in that array is exactly `k`.

- For example, `[1,2,3,1,2]` has `3` different integers: `1`, `2`, and `3`.

A **subarray** is a **contiguous** part of an array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,1,2,3], k = 2
Output: 7
Explanation: Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2]

```

 **Example 2:** 

```
Input: nums = [1,2,1,3,4], k = 3
Output: 3
Explanation: Subarrays formed with exactly 3 different integers: [1,2,1,3], [2,1,3], [1,3,4].

```

 

 **Constraints:** 

- `1 <= nums.length <= 2 * 104`
- `1 <= nums[i], k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 49 ms (beats 64.96%)  
**Memory:** 49.4 MB (beats 69.70%)  
**Submitted:** 2027-01-01T02:42:04.597Z  

```java
class Solution {

    public int subarraysWithKDistinct(int[] nums, int k) {
        return atmost(nums,k)-atmost(nums,k-1);
    }
        public int atmost(int[]nums,int k){
        int c=0;
        int l=0,r=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        while(r<nums.length){
            map.put(nums[r],map.getOrDefault(nums[r],0)+1);
            while(map.size()>k){
                int x=nums[l];
            map.put(x,map.get(x)-1);
            if(map.get(x)==0){
                map.remove(x);
            }
                
                l++;
            }
            c=c+r-l+1;
            
            r++;
        }
            
        
        return c;

        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/subarrays-with-k-different-integers/)
# Count Number of Nice Subarrays

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers `nums` and an integer `k`. A continuous subarray is called **nice** if there are `k` odd numbers on it.

Return *the number of **nice** sub-arrays*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,2,1,1], k = 3
Output: 2
Explanation: The only sub-arrays with 3 odd numbers are [1,1,2,1] and [1,2,1,1].

```

 **Example 2:** 

```
Input: nums = [2,4,6], k = 1
Output: 0
Explanation: There are no odd numbers in the array.

```

 **Example 3:** 

```
Input: nums = [2,2,2,1,2,2,1,2,2,2], k = 2
Output: 16

```

 

 **Constraints:** 

- `1 <= nums.length <= 50000`
- `1 <= nums[i] <= 10^5`
- `1 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 11 ms (beats 77.82%)  
**Memory:** 59.9 MB (beats 7.43%)  
**Submitted:** 2026-12-30T17:44:44.937Z  

```java
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return getsub(nums,k)-getsub(nums,k-1);
    }
    public int getsub(int[] nums,int k){
        int l=0,r=0,c=0,s=0;
        while(r<nums.length){ 
            s=s+nums[r]%2;
            while(s>k){
                s=s-nums[l]%2;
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

[View on LeetCode](https://leetcode.com/problems/count-number-of-nice-subarrays/)
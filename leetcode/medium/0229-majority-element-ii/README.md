# Majority Element II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array of size `n`, find all elements that appear more than `⌊n / 3⌋` times.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: [3]

```

 **Example 2:** 

```
Input: nums = [1]
Output: [1]

```

 **Example 3:** 

```
Input: nums = [1,2]
Output: [1,2]

```

 

 **Constraints:** 

- `1 <= nums.length <= 5 * 104`
- `-109 <= nums[i] <= 109`

 

 **Follow up:** Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 30.01%)  
**Memory:** 51.6 MB (beats 83.72%)  
**Submitted:** 2026-12-23T16:59:07.315Z  

```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int i:nums){
        if(map.get(i)>nums.length/3 && !ans.contains(i)){
        ans.add(i);
        }

        }
        return ans;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element-ii/)
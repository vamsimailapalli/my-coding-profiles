# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the **longest** **substring** without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- `0 <= s.length <= 105`
- `s` consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 202 ms (beats 6.82%)  
**Memory:** 49.8 MB (beats 6.22%)  
**Submitted:** 2026-12-25T15:48:41.205Z  

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int maxsum=0;
        for(int i=0;i<n;i++){
        int[]hash=new int[256];

            for(int j=i;j<n;j++){
                char c=s.charAt(j);
                if(hash[c]==1){
                    break;
                }
                maxsum=Math.max(maxsum,j-i+1);
                hash[c]=1;
                

            }
        }
        return maxsum;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
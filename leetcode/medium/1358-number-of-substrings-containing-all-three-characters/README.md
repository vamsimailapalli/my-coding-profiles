# Number of Substrings Containing All Three Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s` consisting only of characters *a*, *b* and *c*.

Return the number of substrings containing **at least**  one occurrence of all these characters *a*, *b* and *c*.

 

Original
Java
 **Example 1:** 

```
Input: s = "abcabc"
Output: 10
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc", "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again). 

```

 **Example 2:** 

```
Input: s = "aaacb"
Output: 3
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "aaacb", "aacb" and "acb". 

```

 **Example 3:** 

```
Input: s = "abc"
Output: 1

```

 

 **Constraints:** 

- `3 <= s.length <= 5 x 104`
- `s` only consists of `'a'`, `'b'` or `'c'` characters.

## Solution

**Language:** Java  
**Runtime:** 16 ms (beats 39.03%)  
**Memory:** 45.8 MB (beats 61.20%)  
**Submitted:** 2026-12-28T16:53:53.145Z  

```java
class Solution {
    public int numberOfSubstrings(String s) {
        int [] freq=new int[3];
        int left=0,right=0,count=0;
        while(right<s.length()){
            freq[s.charAt(right)-'a']++;
        while(freq[0]>0 && freq[1]>0 && freq[2]>0){
            count=count+s.length()-right;
            freq[s.charAt(left)-'a']--;
            left++;
        }
        right++;
        }
        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/)
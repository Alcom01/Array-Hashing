# Valid Anagram

## Problem 
Given two strings `s` and `t`, return `true` if the two strings are anagrams of each other, otherwise return `false`.
An anagram is a string that contains the exact same characters as another string, but the order of the characters can be different.

## Solution
We can solve this problem using `hash maps`.
First, we declare two hash maps: `countS` for string `s` and `countT` for string `t`.
Next, we iterate over each string to record how many times each character appears in the corresponding hash map.
Finally, we compare the two hash maps—if they are equal, the strings are `anagrams`. otherwise, they are not.


## Code Implementation

```java
private static boolean isAnagram(String s, String t){
        // if they are not equal in length they can't be anagrams.
       if(s.length() != t.length()){
           return false;
       }
       // map to count occurrence of each character in string S.
        Map<Character,Integer> countS = new HashMap<>();
       // map to occurrence of each character in string T.
        Map<Character,Integer> countT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            // Key -> index of character , Value -> 0 if by default add +1 if it occurs
            countS.put(s.charAt(i),countS.getOrDefault(s.charAt(i),0)+1);
            countT.put(t.charAt(i),countT.getOrDefault(t.charAt(i),0)+1);

        }
        // check if each character occurred same amount time in each string.
        return countS.equals(countT);

    }
````
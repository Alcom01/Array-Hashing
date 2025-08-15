# Problem
Given an array of strings `strs`, group all `anagrams` together into `sublists`. You may return the output in any order.
An `anagram` is a string that contains the exact same characters as another string, but the order of the characters can be different.

## Solution
We can use hashmap to solve this problem key will be sorted string for each same letter combination,
value will be list of anagrams that corresponds to sortedKey.


## Code Implementation
```java

 private static List<List<String>> groupAnagrams(String[] strs) {
        // K-> sorted string(eg. tan , nat for these anagrams will be ant
        // V -> anagrams( tan nat)
      Map<String ,List<String>> result = new HashMap<>();
      for( String s : strs){
          // we have to sort the string in order to do so we have to cast string to charArray.
          char[] charArr =  s.toCharArray();
          // sorting the array(which will be our key)
          Arrays.sort(charArr);
          // creating a string key for grouping anagrams.
          String sortedKey = new String(charArr);
           // if list corresponding to sortedKey doesn't exist create  a new arraylist.
          result.putIfAbsent(sortedKey,new ArrayList<>());
          // NOTE : anagrams point to same list( so new ArrayList will be exact same as anagrams if they have same key)
          List<String> anagrams = result.get(sortedKey);
          // add anagrams to a list according to their key.
          anagrams.add(s);
      }
      // finally return list of anagrams.
      return  new ArrayList<>(result.values());

    }

```
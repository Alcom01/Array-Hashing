
# Problem
Given an array of integers `nums`, return the length of the `longest consecutive` sequence of elements that can be formed.

A ***consecutive sequence*** is a sequence of elements in which each element is exactly 1 greater than the previous element. The elements do not have to be consecutive in the original array.

You must write an algorithm that runs in ***O(n)*** time.

## Solution
Use a ***HashSet*** to store all numbers (handles duplicates, `O(1)` lookup).

Iterate through each number:

If `(num - 1)`is not in the set → num is a sequence start.

Expand the sequence by checking ***(num + 1), (num + 2), ...*** while they *exist* in the *set*.

Track the maximum sequence length with Math.max.

Return the longest length.




## Code Implementation

```java
 public int longestConsecutive(int[] nums) {
    Set<Integer> numUnqSet = new HashSet<>();

    for(int num : nums){
        numUnqSet.add(num);
    }
    int longest = 0;

    for(int  num : nums){
        if(!numUnqSet.contains(num-1)){
            int length = 1;
            while(numUnqSet.contains(num + length)){
                length++;
            }
            longest = Math.max(longest,length);
        }
    }
    return longest;

}
````
Author Alcom01
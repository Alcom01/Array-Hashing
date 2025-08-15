# Contains Duplicate

## Problem
Given an integer array `nums`, return `true` if any value appears more than once in the array, otherwise return `false`.

## Solution 
- For given  integer array nums we have to check all values within the array is unique,
 brute for solution would be running loop within the loop and check if are there any duplicates which will be  **O($n^2$)**
 
- A better approach will be using *hashset* since it only allow unique values, we can make use of that functionality.

## Code Implementation

```java
private static boolean hasDuplicate(int[] nums) {
    // Created a HashSet called paired
    Set<Integer> uniqueNums =  new HashSet<>();

    // getting all elements in array by using for-each loop
    for(int num : nums){
        // check if hash set paired  already contains that  number
        // finish the code return true.
        if(uniqueNums.contains(num)){
            return true;
        }
        // if it doesn't exist in our hashSet add that number to hash set
        uniqueNums.add(num);
    }
    // if there is no duplicate values then return false;
    return false;

}
```


Author Alcom01
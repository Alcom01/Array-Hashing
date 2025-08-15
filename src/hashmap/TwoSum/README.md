# Problem
Given an array of integers `nums` and an integer `target`, return the indices  `i` and `j` such that `nums[i] + nums[j] == target` and `i != j`.

You may assume that every input has exactly **one** pair of indices `i` and `j` that satisfy the condition.
Return the answer with the ***smaller*** index first.


## Solution
We could check every pair of numbers in array,this would be an  **O($n^2$)**
Is there any better way to do it? 
Yes there is !! We can use *hashmap* to store difference between the target and number at index
inside loop we can get the difference and check if our hashmap contains that difference, if it does we can just simply return array of index that holds difference and current index.



## Code Implementation

````java
 private static int[] twoSum(int[] nums, int target) {
    Map<Integer,Integer> diff = new HashMap<>();

    for(int i = 0; i < nums.length; i++){
        // getting the difference between target and current number.
        int difference = target - nums[i];

        //check if our difference exists in hashmap
        if(diff.containsKey(difference)){
                /* if it is return
                 indices of two values that adds up to target */
            return new int[]{diff.get(difference),i};
        }
        // else take current value as a key, and it's index as value
        diff.put(nums[i],i);
    }
    // if we couldn't find two values that add  up to target return an empty array.
    return new int[]{};
}


````
Author Alcom01
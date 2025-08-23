# Problem
Given an integer array `nums` and an integer `k`, return the `k` most frequent elements within the array.

The test cases are generated such that the answer is always unique.

You may return the output in **any order**.

# Solution 
We first count the `frequency` of each number using a hashmap.
Then, instead of sorting, we use a `bucket array` where the index represents the frequency and each bucket stores numbers that appear that many times.
Finally, we iterate from the highest frequency downwards, collecting numbers until we have k.

This gives O(n) time complexity on average, since we only pass through the array a few times.

# Code Implementation
```java
private static int[] topKFrequent(int[] nums, int k) {
    
        Map<Integer,Integer> countOfOcc = new HashMap<>();
        List<Integer>[] frequency = new List[nums.length + 1];

        for(int i = 0; i < frequency.length; i++){
            frequency[i]  = new ArrayList<>();
        }
        for(int n : nums){
            countOfOcc.put(n, countOfOcc.getOrDefault(n,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : countOfOcc.entrySet()){
            List<Integer> numberOfOcc = frequency[entry.getValue()];
            int numberThatOccurred    = entry.getKey();
            numberOfOcc.add(numberThatOccurred);
        }
        int[] res = new int[k];
        int index = 0;
        for (int i = frequency.length - 1; i > 0 && index < k; i--) {
            for (int n : frequency[i]) {
                res[index++] = n;
                if (index == k) {
                    return res;
                }
            }
        }
        return res;
    }

```
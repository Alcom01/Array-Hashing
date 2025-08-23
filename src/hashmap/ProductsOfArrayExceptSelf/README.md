# Problem
Given an integer array `nums`, return an array output where `output[i]` is the product of all the elements of nums except nums[i].

Each product is guaranteed to fit in a 32-bit integer.

## Solution
We need to compute the product of all elements except the current one.
The tricky part is `handling zeros`.

*Step 1*. Count zeros and compute product of non-zero numbers

 *Step 2*. Initialize `totalProduct = 1` and `zeroCount = 0`.

 *Step 3*. Iterate through the array:

*Last Step*
If the number is `zero`, increment `zeroCount`.

Otherwise, multiply it into `totalProduct`.

## Code Implementation
```java
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int totalProduct = 1;
        int zeroCount = 0;
        int length = nums.length;
        Map<Integer,Integer> numsAtIndex = new HashMap<>();

        for(int i = 0; i < length; i++){
            numsAtIndex.put(i,nums[i]);
            if(nums[i] == 0){
                zeroCount++;
            }else{
                totalProduct = totalProduct * nums[i];
            }
        }
        int[] products = new int[length];

        for(int j = 0; j < length; j++){
            if(zeroCount > 1){
                return new int[length];
            }else if (zeroCount == 1){
                products[j] = (numsAtIndex.get(j) == 0) ? totalProduct : 0;
            }else{
                products[j] = totalProduct / (numsAtIndex.get(j));
            }
        }
        return products;

    }
}  
```
Author Alcom01
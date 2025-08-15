package hashmap.TwoSum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Two2Sum {

    public static void main(String[] args){
     int[] nums1 = {3,4,5,6};
     int  target1 = 7;
     int[] nums2 = {15,18,21,100};
     int  target2 = 118;

     int[] indices1 =  twoSum(nums1, target1);
     System.out.println(Arrays.toString(indices1));

     int[] indices2 =  twoSum(nums2, target2);
     System.out.println(Arrays.toString(indices2));


    }

    private static int[] twoSum(int[] nums, int target) {
        /* Brute Force O(n^2)
        for(int i = 0; i < nums.length; i++){
            for(int j = 1; j < nums.length; j++){
                if(i !=j){
                    if(nums[i] + nums[j] == target){
                        return new int[]{i,j};
                    }
                }
            }
        }
        return new int[]{};

         */


         // Optimal Solution (Using Hashmap)
        // k:number(number at current index) -> v: index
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
}

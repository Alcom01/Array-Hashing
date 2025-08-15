package hashset.ContainsDuplicate;

import java.util.HashSet;
import java.util.Set;

/*Problem:Given an integer array nums,
return true if any value appears more than once in the array, otherwise return false.
 */
public class ContainsDup {

    public static void main(String[] args){
    int[] nums1 = {1,2,3,3};
    int[] nums2 = {1, 2, 3, 4};

       System.out.println("nums1: "+ hasDuplicate(nums1));
       System.out.println("nums2: "+ hasDuplicate(nums2));
    }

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
}

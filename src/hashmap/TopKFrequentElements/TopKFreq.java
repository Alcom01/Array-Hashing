package hashmap.TopKFrequentElements;

import java.util.*;

public class TopKFreq {
    public static void main(String[] args){
        int[] nums = {1,2,2,3,3,3};
        int k = 2;

        int[] topK = topKFrequent(nums,k);
        System.out.println(Arrays.toString(topK));

    }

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
}

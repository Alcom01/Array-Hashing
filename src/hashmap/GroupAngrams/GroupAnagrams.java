package hashmap.GroupAngrams;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args){
        String[] strs1 = {"act","pots","tops","cat","stop","hat"};
        String[] strs2 = {"X"};
        String[] strs3 = {};

        List<List<String>> groupedAnagrams1 = groupAnagrams(strs1);
        System.out.println(groupedAnagrams1);

        List<List<String>> groupedAnagrams2 = groupAnagrams(strs2);
        System.out.println(groupedAnagrams2);

        List<List<String>> groupedAnagrams3 = groupAnagrams(strs3);
        System.out.println(groupedAnagrams3);
     }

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
}

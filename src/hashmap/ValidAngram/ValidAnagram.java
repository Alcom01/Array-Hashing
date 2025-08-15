package hashmap.ValidAngram;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    public static  void main(String[] args){
        String s = "racecar";
        String t = "carrace";

        String k = "jar";
        String m = "jam";

        System.out.println(isAnagram(s,t));
        System.out.println(isAnagram(k,m));


    }

    private static boolean isAnagram(String s, String t){
        // if they are not equal in length they can't be anagrams.
       if(s.length() != t.length()){
           return false;
       }
       // map to count occurrence of each character in string S.
        Map<Character,Integer> countS = new HashMap<>();
       // map to occurrence of each character in string T.
        Map<Character,Integer> countT = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            // Key -> index of character , Value -> 0 if by default add +1 if it occurs
            countS.put(s.charAt(i),countS.getOrDefault(s.charAt(i),0)+1);
            countT.put(t.charAt(i),countT.getOrDefault(t.charAt(i),0)+1);

        }
        // check if each character occurred same amount time in each string.
        return countS.equals(countT);

    }
}

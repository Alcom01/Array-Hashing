# Problem
Design an algorithm to encode a list of strings to a single string. The encoded string is then decoded back to the original list of strings.

Please implement `encode` and `decode`

## Solution
*Encode*: For each string, store its `length`, a `delimiter (#)`, and then the string itself. This guarantees we can separate them even if the string contains #.
*Decode*: Read the length before #, then use it to extract the exact substring, and repeat until the end.
This works for any input because the length tells us exactly how many characters to read, avoiding delimiter conflicts.



## Code Implementation
```java
 public String encode(List<String> strs) {
        StringBuilder res  = new StringBuilder();
        for(String s : strs){
            res.append(s.length()).append('#').append(s);
        }
        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while( i < str.length()){
            int j = i;
            while(str.charAt(j) !='#'){
                j++;
            }
            int length = Integer.parseInt(str.substring(i,j));
            i = j + 1;
            j = i + length;
            res.add(str.substring(i,j));
            i = j;
        }
        return res;

    }



```


Author Alcom01
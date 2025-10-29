//Problem: Find the length of the longest substring in a given string that does not have 
//repeating characters.
import java.util.*;

public class longestSubstringWithoutRepeatingCharacter {
    public static int lengthOfLoongestSubstring(String s){
        if(s==null || s.length()==0){
            return 0;
        }

        Map<Character,Integer> charIndexMap=new HashMap<>();
        int maxLength=0;
        int start=0;

        for(int end=0;end<s.length();end++){
            char currentChar=s.charAt(end);
            if(charIndexMap.containsKey(currentChar)){
                start=Math.max(start,charIndexMap.get(currentChar)+1);
            }
            charIndexMap.put(currentChar,end);
            maxLength=Math.max(maxLength,end-start+1);
        }
        return maxLength;
    }
    public static void main(String[] args) {
    String str1 = "abcabcbb";
    System.out.println("Longest substring length for '" + str1 + "': " + lengthOfLoongestSubstring(str1));
    }

}

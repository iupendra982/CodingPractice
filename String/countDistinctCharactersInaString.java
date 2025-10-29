//Problem: Count the number of unique characters in a given string.
import java.util.HashSet;
import java.util.Set;

public class countDistinctCharactersInaString {
    public static int countDistinct(String s){
        if(s==null || s.length()==0){
            return 0;
        }
        //hashset stores only unique values
        Set<Character>distinctChars=new HashSet<>();
        for(char c:s.toCharArray()){
            distinctChars.add(c);
        }
        return distinctChars.size();
    }
    public static void main(String[] args) {
        String str="hello world";
        System.out.println("Number of distinct characters : "+countDistinct(str));
    }
}

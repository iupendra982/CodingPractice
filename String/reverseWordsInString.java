//Problem: Given a string, reverse the order of words in it. For example, "the sky is blue" 
//should become "blue is sky the".
public class reverseWordsInString {
    public static String reverseWords(String s){
        //trim() removes any spaces at the beginning and end of the string
        s=s.trim();
        //(\\s+ is a regex: \s means space, and + means one or more spaces.)
        String[]words=s.split("\\s+");
        StringBuilder reversed=new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            reversed.append(words[i]);

            if(i>0){
                reversed.append(" ");
            }
        }
        return reversed.toString();
    }
    public static void main(String[] args) {
    String sentence = "  the sky is blue  ";
    System.out.println("Original: '" + sentence + "'");
    System.out.println("Reversed: '" + reverseWords(sentence) + "'");
    }
}

public class removeVowels {
    public static String removeVowelss(String s){
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            char lc=Character.toLowerCase(c);
            if(lc!='a' && lc!='e' && lc!='i' && lc!='o' && lc!='u'){
                sb.append(c);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String s="leetcodeisacommunityforcoders";
        System.out.println(removeVowelss(s));
    }    
}

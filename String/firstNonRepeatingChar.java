public class firstNonRepeatingChar {
    public static int firstUniqChar(String s){
        int freq[]=new int[256];
        for(char c:s.toCharArray()){
            freq[c]++;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)]==1){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String s="leetcode";
        System.out.println("Index "+firstUniqChar(s));
        System.out.println(s.charAt(firstUniqChar(s)));
    }
}

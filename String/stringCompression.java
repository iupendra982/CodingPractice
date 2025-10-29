public class stringCompression {
    public static String compress(String s){
        if(s.isEmpty()) return s;
        StringBuilder sb=new StringBuilder();
        char prev=s.charAt(0);
        int count=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==prev){
                count++;
            }else{
                sb.append(prev);
                if(count>1){
                    sb.append(count);
                }
                prev=s.charAt(i);
                count=1;
            }
        }
        sb.append(prev);
        if(count>1){
            sb.append(count);
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String s="aaabbbccccddddde";
        System.out.println(compress(s));
    }
}

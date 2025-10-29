// Reverse string using char array (in-place)
public class reverseString {
    public static String reverseInPlace(String s){
        char[]a=s.toCharArray();
        int left=0;
        int right=a.length-1;
        while(left<right){
            char temp=a[left];
            a[left]=a[right];
            a[right]=temp;
            left++;
            right--;
        }
        return new String(a);
    }
    public static void main(String[] args) {
        String s="hello";
        System.out.println(reverseInPlace(s));
    }
}

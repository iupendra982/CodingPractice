//Move special characters to end (stable)

public class moveSpeccialCharactersToEnd {
    public static String moveSpecialToEnd(String s){
        StringBuilder letters=new StringBuilder();
        StringBuilder specials=new StringBuilder();

        for(char c:s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                letters.append(c);
            }else{
                specials.append(c);
            }
        }
        return letters.append(specials).toString();

    }
    public static void main(String[] args) {
        String str="ab#@ac123$";
        System.out.println(moveSpecialToEnd(str));
    }
}

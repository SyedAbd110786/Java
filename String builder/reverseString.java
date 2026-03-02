public class reverseString {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Abdullah");

        for(int i = 0;i < sb.length()/2;i++){
            int first = i;
            int last = sb.length() -  1 - i;

            char firstChar = sb.charAt(first);
            char lastChar = sb.charAt(last);

            sb.setCharAt(first, lastChar);
            sb.setCharAt(last,firstChar);
        }
        System.out.println(sb);
    }    
}

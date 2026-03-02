import java.util.*;
public class Stringbuilders {
    public static void main(String[] args){
        StringBuilder  sb = new StringBuilder("Ali");
        System.out.println(sb);
        //charAt
        System.out.println(sb.charAt(0));
    
        // set char at inex
        sb.setCharAt(2,'t');
        System.out.println(sb);
        //insert function
        sb.insert(0,'b');
        System.out.println(sb);

        //delete function in string
        sb.delete(2,3);
        System.out.println(sb);

        //append fuction matlab last main jorna
        sb.append("e");
        sb.append("r");
        System.out.println(sb);
    }
    
}

import java.util.*;

public class concatenation {
    public static void main(String[] args) {
        //concatination
        Scanner sc = new Scanner(System.in);
        String firstName = "Abdullah";
        String lastName = "Shah";
        String fullName = firstName +" "+ lastName;
        System.out.println(fullName);

        //string length
        int length = fullName.length();
        System.out.println("The length of the string is :"+ length);

        //CharAt function

        for(int i = 0;i < length;i++){
            System.out.println(fullName.charAt(i));
        }



    }
}

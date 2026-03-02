import java.util.*;
public class stringQuestion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name");
        String original = sc.next();

        int length = original.length();

        String result = "";

        for(int i = 0; i < length;i++){
            if(original.charAt(i)=='e'){
                result += 'i';
            }
            else{
                result += original.charAt(i);
            }   
        }
        System.out.println(result);
        
        
        
    }
}

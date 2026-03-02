import java.util.*;
public class numberConverter {
    public static String DecimalToBinary(int decimal)
    {
        if(decimal==0){
            return "0";
        }
        String binary = "";
        while(decimal>0){
            binary += decimal%2;
            decimal /= 2;
        }
        return binary;
    }
    public static int binaryTodecimal(String binary){
        int decimal = 0;
        for(int i = binary.length()-1;i>=0;i--){
             decimal = (decimal << 1) + (binary.charAt(i) - '0');
        }
        return decimal;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter decimal number :");
        int decimal = sc.nextInt();

        System.out.println("Enter Binary number :");
        String binary = sc.next();

        String decToBin = DecimalToBinary(decimal);
        System.out.println("decimal to binary :"+ decToBin);

        int binToDec = binaryTodecimal(binary);
        System.out.println("Binary to decimal :"+binToDec);
        
    }
    
}

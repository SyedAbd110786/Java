import java.util.*;
public class decimalTOBinary {

    public static String decimalToBinary(int n){
        if(n==0){
            return "0";
        }
        String binary = "";
        for(int i = 0; n > 0; i++ ){
            binary =  n%2 + binary ;
            n = n/2;
        }
        return binary;
    }
    public static int binaryToDecimal(String bin){
        int decimal = 0;

        for(int i = bin.length()-1; i >= 0; i--){
            //  int power = bin.length() - 1 - i;
            // decimal = decimal + ((bin.charAt(i)-'0') * (int)Math.pow(2, power));
            decimal = decimal * 2 + (bin.charAt(i) - '0');
    

        }
        return decimal;

    }
    public static void main(String[] args) {
       

        int n = 5;
        String binary = decimalToBinary(n);
        System.out.println(binary);
        String bin = "101";
        int decimal =  binaryToDecimal(bin);
        System.out.println(decimal);

        
    }   
}

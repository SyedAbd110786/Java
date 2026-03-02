import java.util.*;

public class NumberSystemConverter {

    public static String decimalToBinary(int n){
        if(n == 0){
            return "0";
        }

        String binary = "";

        while(n > 0){
            binary = (n % 2) + binary;
            
            n = n / 2;
        }

        return binary;
    }

    public static int binaryToDecimal(String binary){
        int decimal = 0;

        for(int i = binary.length() - 1; i >= 0; i--){
              decimal = decimal * 2 + (binary.charAt(i) - '0');
        }

        return decimal;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int decimal = sc.nextInt();

        String binary = decimalToBinary(decimal);
        System.out.println("Binary: " + binary);

        System.out.print("Enter binary number: ");
        String binInput = sc.next();

        int dec = binaryToDecimal(binInput);
        System.out.println("Decimal: " + dec);
    }
}
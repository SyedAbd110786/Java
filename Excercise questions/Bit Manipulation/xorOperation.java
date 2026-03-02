//Write a program to toggle a bit a position = “pos” in a number “n”.
import java.util.*;

public class xorOperation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number :");
        int n = sc.nextInt();
        System.out.print("Etner position :");
        int poss = sc.nextInt();

        //toggling means if it 1 make it 0 or if it 0 make it 1.
        int bitMask = 1<<poss;
        int toggled = n ^ bitMask;  // ^ xor operation which do toggling
        System.out.println("The new number after toggling the bit at position "+ poss+" : "+toggled);
        
    }                                  
}

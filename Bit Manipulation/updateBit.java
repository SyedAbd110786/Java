import java.util.*;

public class updateBit {
    public static void main(String[] args) {
        //updatebit means kisi bhi bit ko ya to  0 banana ya 1;
        //Question : update 2nd bit (position 1) of a number n to 1 or zero (which is decided by user) (n= 0101) which is 5 in decimal
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter :");
        int op = sc.nextInt();

        int n = 5;
        int posi = 1;
        int bitMask = 1<<posi;
        if(op == 1)
        {
            //setting bit to 1;
            int newNumber = bitMask | n;
            System.out.println("New number after setting bit to 1 : "+ newNumber);
        }
        else{
            //clearing a bit (means making it zero)
            int notBitMask = ~(bitMask);
            int newNumber = notBitMask & n;
            System.out.println("New nubmer after setting bit to 0 : " +newNumber);
            //the answer will be 5 because posi is 1,if it is 2 then the answer will become 1;
        }
    
    
    }
}

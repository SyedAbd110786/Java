 // Q1) Write a program to find if a number is a power of 2 or not.
import java.util.Scanner;
public class Question1_findPoweOftwo {
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        //this trick only works for  n > 0
        // jab ham number ko us ke ik pichle wale number se AND operate karaeenge agar wo 0 ke equa hua to 2 ka power hai warna nahi hai ,
        // for example we take 8 (1000) AND with (8-1)which is 7 (0111) == 0 

        // why it fails on non power of 2 number 
        // for example if we take 6(0110) as n 5(0101) as n-1 and perform & operation bw them the answer will have one bit equal to 1 and its not to all bit equal  to zero 
        // as we know that  a number which is power of two have one bit equal to 1 and all other bits are 0 

        if(n>0){

            if ((n & (n - 1)) == 0) {
                System.out.println(n + " is a power of 2");
            } else {
                System.out.println(n + " is NOT a power of 2");
            }

        }
        else{
            System.out.println("Its negative number.Enter only positive number");
        }    
        sc.close();
    }
}
   
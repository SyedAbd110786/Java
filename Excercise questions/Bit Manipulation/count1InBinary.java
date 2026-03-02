import java.util.*;
public class count1InBinary {
    public static int digitChecker(int n){
        if(n==0){
            return 1;
        }
        int digit = 0;
        while(n!=0){
            n = n/2;
            digit++;
        }
        return digit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter nubmer :");
        int n = sc.nextInt();

        int  digit = digitChecker(n);

        int count1 = 0;
        int count0 = 0;
        for(int i = 0; i< digit;i++){
            int BitMask = 1<<i;
            int bit = n & BitMask;
            
            if(bit != 0){
                count1++;
            }
            else if(bit == 0){
                count0++;
            }
        }
            //gpt method
          //  while(n > 0){
//     if((n & 1) == 1){
//         count1++;
//     } else {
//         count0++;
//     }
//     n = n >> 1;
// }
        
        System.out.println("Total  1 :" + count1);
        System.out.println("Total 0 : "+ count0);

        

    }
    
}

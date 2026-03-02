import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //fibonacci series
        System.out.print("Enter number :");
        int n = sc.nextInt();

        int first = 0 ;
        int second = 1;
         
        for(int i = 1; i <= n; i++){
            System.out.print(first);
            int temp = first;
            first = second;
            second = temp + second;      
        }

    }    
}

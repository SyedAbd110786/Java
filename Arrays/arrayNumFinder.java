import java.util.*;

public class arrayNumFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        int size = sc.nextInt();

        int[] arr = new int[size];

        //input array
        for(int i = 0;i < size;i++){
            System.out.print("Enter value "+(i+1)+":");
            arr[i] = sc.nextInt();
        }
        //ask the number from user 

        System.out.print("Enter number to find its  index in array :");
        int n = sc.nextInt();

        for(int i = 0;i < size;i++){
            
            if(arr[i]==n){
                System.out.println("its on index number :" +i);
            
            }
        
           
        }


    }
    
}

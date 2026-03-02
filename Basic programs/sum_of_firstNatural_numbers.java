import java.util.Scanner;

public class sum_of_firstNatural_numbers{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number :");
        int number = sc.nextInt();

        int sum = 0;
        for(int i = 1; i <= number; i++){
            sum = sum + i;
        }
        System.out.print("The sum of natural nubmers :" + sum);
    }
}
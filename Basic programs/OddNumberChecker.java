import java.util.*;

public class OddNumberChecker
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Etner nubmer :");
        int number = sc.nextInt();

        //conditional operations

        if(number % 2 == 0)
        {
            System.out.print("Even number .");
        }
        else
        {
            System.out.print("Odd nubmer .");
        }


    }
}

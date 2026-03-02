import java.util.*;

public class tableOfNumber{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Etner a nubmer :");
        int number = sc.nextInt();

        for(int i = 1; i <= 10; i++)
        {
            int multi = number * i;
            System.out.println(i + " X "+ number +" = " + multi);
        }
    }
}

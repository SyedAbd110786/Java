import java.util.*;

public class averageFunction {
    public static float AverageCalc(int n1,int n2,int n3){
        float average = (float)(n1 + n2 + n3) /(float)3;
        return average;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number :");
        int n1 = sc.nextInt();
        System.out.print("Enter second number :");
        int n2 = sc.nextInt();
        System.out.print("Enter Third number :");
        int n3 = sc.nextInt();

        float average = AverageCalc(n1,n2,n3);
        System.out.println(average);
    }
}

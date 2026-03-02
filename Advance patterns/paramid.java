import java.util.Scanner;
public class paramid{
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

System.out.print("Enter nubmer :");
int nubmer = sc.nextInt();

for (int i = 1; i <= nubmer; i++){
    for (int j = 1; j <= i;j++)
    {
        System.out.print("*");
    }
    System.out.println();
}


        
    }
}
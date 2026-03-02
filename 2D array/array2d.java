import java.util.*;

public class array2d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter rows :");
        int row = sc.nextInt();
        System.out.print("Enter columns :");
        int col = sc.nextInt();

        int[][] arr = new int[row][col];
        //for input 
        for(int i = 0;i < row; i++){
            for(int j = 0;j < col;j++){
            System.out.print("Etner value at [" + i +"][" +j + "] :");
                arr[i][j] = sc.nextInt();
            }
        }
        //for output
        for(int i= 0; i < row;i++){
            for(int j = 0;j < col;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }
}

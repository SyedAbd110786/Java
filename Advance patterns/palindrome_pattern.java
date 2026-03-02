public class palindrome_pattern {
    public static void main(String[] args) {
        
        //palindrome number's paramid 
        int n = 5; 

        for(int i = 1;i <= n;i++){
            //for first half

            //for spaces
            for(int j = 0;j < n-i;j++){
                System.out.print(" ");
            }
            //for numbers
           for (int k = i; k >= 1;k--){
            System.out.print(k);
           }
           //for second half 
           for (int l = 2; l <=i;l++){
            System.out.print(l);
           }
            System.out.println();
        }
        
    }
}

public class butterflyneet {
    public static void main(String[] args) {
        int  n = 4;


        //for top
        for (int i = 1;i <= n;i++){
            //for stars
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            //for spaces
            for (int k = 1 ; k <= 2* (n-i);k++){
                System.out.print(" ");
            }
            //for stars
            for(int l = 1; l <= i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
        //for bottom
        for (int i = n;i >= 1;i--){
            //for stars
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            //for spaces
            for (int k = 1 ; k <= 2* (n-i);k++){
                System.out.print(" ");
            }
            //for stars
            for(int l = 1; l <= i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
        
        //tags
    }
}

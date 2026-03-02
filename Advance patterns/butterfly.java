public class butterfly {
    public static void main(String[] args) {
        int number = 8;
        int tempN1 = number;

        for(int i = 1; i <= (number / 2);i++){
            for(int j =1; j <= i ;  j++){
                System.out.print("*");
            }
            //spaces
            
            int spformula = tempN1-2;
            tempN1 = spformula;
            for(int sp = 0; sp <spformula;sp++){
                System.out.print(" ");
            }
            
            //for stars
            for(int st =1; st <= i; st++){
                System.out.print("*");
            }
            
            System.out.println();
        }
        //bottom shape
        int tempN2 = number;
        for(int i = number / 2; i >= 1;i--){
            for(int j =1; j <= i ;  j++){
                System.out.print("*");
            }
            //spaces
            
            int spformula2 = tempN1 + 2;
            tempN1 = spformula2;
            for(int sp = 0; sp < spformula2-2;sp++){
                System.out.print(" ");
            }
            
            //for stars
            for(int st =1; st <= i; st++){
                System.out.print("*");
            }
            
            System.out.println();
        }

       

       
    }
}

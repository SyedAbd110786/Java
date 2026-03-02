public class number_paramid {
    public static void main(String[] args) {

        //paramid of numbers
        int n = 4;
        for(int i = 1; i <=  n; i++){
            //for spaces
            for(int j = 0; j < n-i;j++){
                System.out.print(" ");
            }
            // for nubmers 
            for ( int k = 0; k < i; k++){
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.println();   
        }



    }
}

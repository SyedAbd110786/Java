public class getBit {
    public static void main(String[] args){
//Get bit operation
        int n = 5; // in binary 5 = 0101
        int poss = 2;
        int bitMask = 1<<poss;
        System.out.println(bitMask);
        if((bitMask & n) == 0)  {
            System.out.println("The bit was zero ");
        }
        else {
            System.out.println("The bit is one");
        }
    }
    
}

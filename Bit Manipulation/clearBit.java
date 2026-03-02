public class clearBit {
    public static void main(String[] args){
        //clear bit means settting a bit to zero (0);
        int n = 5;
        int poss = 2;
        int BitMask = 1<<poss;
        int notBitMask = ~(BitMask);
        int newNumber =notBitMask & n;
        System.out.println(newNumber);
    }
}

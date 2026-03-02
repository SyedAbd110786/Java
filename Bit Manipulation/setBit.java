//Ques:Set the 2nd ( position =1 ) of a number n = 0101 which is 5 in decimal 
public class setBit{
    public static void main(String[] args){
        //we can set a particular bit to 1 in any binary number to change the number 

       int n = 5;
       int poss = 1;
       int bitMask = 1<<poss;

       int newNubmer  = bitMask | n;
       System.out.println(newNubmer);
    }
      
}
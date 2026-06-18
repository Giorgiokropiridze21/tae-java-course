/** @author Giorgi Okropiridze */


package homework4;

public class EvenOddCounter {
    public static void main(String [] args){
        int birthYear = 2005;
        int lastTwo = birthYear % 100;



        int oddCounter = 0;
        int evenCounter = 0;


        for (int i = 1; i <= lastTwo; i ++){
            if(i % 2 ==0){
                evenCounter++;
            }
            else{
                oddCounter++;
            }
//            System.out.println(i);
        }


        System.out.println(oddCounter);
        System.out.println(evenCounter);
    }
}

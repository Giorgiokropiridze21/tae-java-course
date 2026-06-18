/** @author Giorgi Okropiridze */

package homework4;

public class Factorial {
    public static void main(String [] args){
        int birthMonth = 4;
        long fctl = 1;
        int i = 1;

        if (birthMonth < 1 || birthMonth > 12){
            System.out.println("არავალიდური რიცხვი");
        }else {
            while (i <= birthMonth) {
                fctl *= i;
                i++;
            }


            System.out.println(fctl);
        }
    }
}

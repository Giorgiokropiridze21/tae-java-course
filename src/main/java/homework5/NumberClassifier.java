/** @author <Giorgi Okropiridze> */

package homework5;

public class NumberClassifier {

    public static void main (String[] args){
        System.out.println(classify(5));
        System.out.println(classify(5.1));
        System.out.println(classify(-1));
        System.out.println(classify(0));
        System.out.println(classify(5.0));
        System.out.println(classify(-2.1));
        System.out.println(classify(-6.0));
    }









    public static String classify(int n) {
        if (n > 0) {
            return "Positive";
        } else if (n < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    public static String classify(double n){
        String sign;

        if (n > 0) {
            sign = "Positive";
        } else if (n < 0) {
            sign = "Negative";
        } else {
            sign = "Zero";
        }

        if (n % 1 == 0){
            return sign + " · Whole double ";
        }
        else {
            return sign + " · Decimal";
        }





        }
    }


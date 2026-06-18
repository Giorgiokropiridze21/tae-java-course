/** @author Giorgi Okropiridze */

package homework4;

public class Calculator {
    public static void main(String[] args){
        double num1 = 100;
        double num2 = 0;
        char operator = '/';

        switch (operator){
            case '+':
                System.out.println(num1 + num2);
                break;
            case '-':
                System.out.println(num1 - num2);
                break;
            case '/':
                if(num2 == 0){
                    System.out.println("ნულზე გაყოფა არ შეიძლება");
                    break;
                }else{
                System.out.println(num1 / num2);
                break;
        }
            case '*':
                System.out.println(num1 * num2);
                break;
            default:
                System.out.println("უცნობი ოპეარატორი");
                break;
        }
    }

}

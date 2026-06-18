/** @author Giorgi Okropiridze */

package homework8;

public class InputValidator {
        public static int processAge(String input) throws NumberFormatException, IllegalArgumentException{
            int age = Integer.parseInt(input);
            if (age < 0){
                throw new IllegalArgumentException("ასაკი არ შეიძლება იყოს უარყოფითი: " + age);

            }
            return age * 12;
        }

        public static void main(String[] args){
            String[] testInputs = {"25","abc","-3"};

            for (String input : testInputs){
                try{
                    int months = processAge(input);
                    System.out.println("თვეებში: " + months);
                } catch (NumberFormatException e) {
                    System.out.println("NumberFormatException: სტრიქონი არ არის რიცხვი - " + input);
                } catch (IllegalArgumentException e) {
                    System.out.println("IllegalArgumentException: " + e.getMessage());
                }
            }
        }

}

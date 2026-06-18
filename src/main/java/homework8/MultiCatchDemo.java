/** @author Giorgi Okropiridze */

package homework8;

public class MultiCatchDemo {

    public static void processInput(String input){
        try{
            int result = Integer.parseInt(input);
            int[] arr = {10,20};
            System.out.println(arr[result] / result);
        }catch(NumberFormatException e){
            System.out.println("შეცდომა: სტრიქონი არ არის რიცხვი - " + input);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("შეცდომა: ინდექსი სცდება მასივის ზომას - " + input);
        } catch (ArithmeticException e){
            System.out.println("შეცდომა: ნულზე გაყოფა - " + input);
        }
    }

    public static void main(String[] args){
        processInput("abc");
        processInput("0");
        processInput("99");
        processInput("1");
    }
}

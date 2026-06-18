/** @author Giorgi Okropiridze */

package homework8;

public class AgeValidator {

    public static void validate(int age) throws InvalidAgeException{
        if(age < 0 || age > 150){
            throw new InvalidAgeException("ასაკი არასწორია: " + age + ". უნდა იყოს 0-დან 150-მდე.");
        }
        System.out.println("ასაკი სწორია: " + age);
    }

    public static void main(String[] args){
        int [] testAges = {25,-5,200};

        for (int age: testAges){
            try{
                validate(age);
            } catch (InvalidAgeException e) {
                System.out.println("InvalidAgeException " + e.getMessage());
            }
        }
    }
}

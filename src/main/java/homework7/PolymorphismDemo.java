/** @author Giorgi Okropiridze */

package homework7;

public class PolymorphismDemo {

    public static void main(String[] args){
        Animal[] animals = {
            new Dog("Toto"),
            new Dog("Beethoven"),
            new Cat("Figaro"),
            new Cat("Cheshire")
        };

        for (Animal a : animals){
            if (a instanceof Dog) {
                System.out.println(a.name + " (Dog): ");
            }else if (a instanceof Cat){
                    System.out.println(a.name + " (Cat): ");
            }
            a.makeSound();
            a.sleep();
            }
        }
    }


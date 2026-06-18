/** @author Giorgi Okropiridze */

package homework6;

public class Animal {
    protected String name;

    public Animal(String name){
        this.name = name;
    }


    public void makeSound(){
        System.out.println("some sound");
    }

    public static void main(String[] args){
        Animal animal = new Animal("Cat");
        animal.makeSound();
        Dog dog = new Dog("Rex");
        dog.makeSound();
    }
}

/** @author Giorgi Okropiridze */

package homework6;

public class Shape {

    public double area(){
        return 0.0;
    }

    public static void main(String[] args){
        Shape rectangle = new Rectangle(4,5);
        Shape circle = new Circle(3);
        System.out.println(rectangle.area());
        System.out.println(circle.area());
    }
}

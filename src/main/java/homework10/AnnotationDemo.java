/** @author Giorgi Okropiridze */

package homework10;

import java.lang.reflect.Method;

public class AnnotationDemo {

    @Author(name = "Giorgi Okropiridze", date = "2025-21-04")
    public void firstMethod() {
        System.out.println("First method running");
    }

    @Author(name = "Aureliano Buendia")
    public void secondMethod(){
        System.out.println("Second method running");
    }

    public static void main(String[] args) throws Exception{
        Class<AnnotationDemo> clazz = AnnotationDemo.class;

        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Author.class)){
                Author annotation = method.getAnnotation(Author.class);
                System.out.println("Method: " + method.getName());
                System.out.println("Author: " + annotation.name());
                System.out.println("Date: " + annotation.date());
            }
        }
    }
}

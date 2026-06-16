/** @author Giorgi Okropiridze */

package homework9;

import java.util.ArrayList;
import java.util.List;

public class ListUtilities {

    public static <T> void printList(List<T> list){
        for (T item : list){
            System.out.println(item);
        }
    }

    public static <T> T getFirst(List<T> list){
        return list.get(0);
    }

    public static void main(String[] args){
        List<String> names = new ArrayList<>();
        names.add("Giorgi");
        names.add("Nika");
        names.add("Lasha");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        printList(names);
        System.out.println("First name: " + getFirst(names));

        printList(numbers);
        System.out.println("First number: " + getFirst(numbers));
    }
}

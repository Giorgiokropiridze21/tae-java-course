/** @author Giorgi Okropiridze */

package homework9;

import java.util.HashMap;

public class PhoneBook {

    public static String findPhone(HashMap<String, String> phoneBook, String name){
        if (phoneBook.containsKey(name)){
            return phoneBook.get(name);
        }
        return "არ მოიძებნა";
    }

    public static void main(String[] args){
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Giorgi", "592-07-18-68");
        phoneBook.put("Lasha", "557-17-29-69");
        phoneBook.put("Nika", "515-43-13-67");
        phoneBook.put("Luka", "559-11-12-66");

        System.out.println("Giorgi: " + findPhone(phoneBook, "Giorgi"));
        System.out.println("Mariam: " + findPhone(phoneBook, "Mariam"));


        for (String name : phoneBook.keySet()){
            System.out.println(name + " -> " + phoneBook.get(name));
        }
    }
}

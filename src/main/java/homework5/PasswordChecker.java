/** @author <Giorgi Okropiridze> */

package homework5;

public class PasswordChecker {
    public static void main(String[] args){
        System.out.println(isStrong("Hello123"));
        System.out.println(isStrong("hello"));
        System.out.println(isStrong("HELLO123"));
        System.out.println(isStrong("123"));
    }

    public static boolean isStrong(String password) {
        if (password.length() < 8) {
            return false;
        }
            boolean isUpperCase = false;
            boolean isDigit = false;

            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);
                if (Character.isDigit(c)) {
                    isDigit = true;
                }  if (Character.isUpperCase(c)) {
                    isUpperCase = true;
                }
            }
        return isUpperCase && isDigit;
        }
    }


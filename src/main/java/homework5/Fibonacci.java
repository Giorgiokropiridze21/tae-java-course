/** @author <Giorgi Okropiridze> */

package homework5;

public class Fibonacci {
    public static void main(String[] args){
        int age = 21;

        System.out.println("fib("+ age + ") = " + fib(age));

        System.out.println(fib(10));
        System.out.println(fib(20));
        System.out.println(fib(25));

    }

    public static long fib(int n){
        if (n ==0){
            return 0;
        }

        if (n == 1){
            return 1;
        }

        long prev = 0; //wina
        long curr = 1; //axlandeli

        for (int i =2; i <= n; i++){
            long next = prev + curr;
            prev = curr;
            curr = next;
        }

        return curr;
    }
}

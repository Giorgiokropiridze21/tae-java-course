/** @author <Giorgi Okropiridze> */

package homework5;

public class SumEvens {
    public static void main(String[] args){
        System.out.println(sumEvens(1, 42));
    }

    public static int sumEvens(int from, int to){
        int sum = 0;

        for(int i = from; i <= to ; i++){
            if(i % 2 == 0){
                sum += i;
            }

        }
        return sum;
    }
}

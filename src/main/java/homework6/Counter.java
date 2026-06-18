/** @author Giorgi Okropiridze */

package homework6;

public class Counter {
    int count;
    int maxValue;

    public Counter(){
        this.count = 0;
        this.maxValue = Integer.MAX_VALUE;
    }

    public Counter(int maxValue){
        this.count = 0;
        this.maxValue = maxValue;
    }

    public void increment(){
        if (count < maxValue){
            count ++;
        }
    }

    public void reset(){
        count = 0;
    }

    public void countTo(int target){
        for (int i = 1; i <= target; i++){
            increment();
        }
    }

    public static void main(String[] args){
        Counter c = new Counter();
        c.countTo(5);
        System.out.println(c.count);
        c.reset();
        System.out.println(c.count);
    }
}

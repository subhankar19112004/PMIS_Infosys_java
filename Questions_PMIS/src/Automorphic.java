import java.util.ArrayList;

public class Automorphic {
    public static void main(String[] args) {
        int n = 1000;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 1; i <= n; i++) {
            int square = i * i;
            int divisor = 1;
            int num = i;
            while(num > 0) {
                divisor = divisor * 10;
                num = num / 10;
            }
            boolean isValid = (square % divisor) == i;
            if(isValid) {
                arr.add(i);
            }
        }
        System.out.println("These are all the numbers that are Automorphic: " + arr);
    }
}

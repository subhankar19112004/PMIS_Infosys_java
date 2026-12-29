import java.util.ArrayList;

public class Amstrong {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 100; i <= 999; i++) {
            if(isAmstrong(String.valueOf(i))) {
                arr.add(i);
            }
        }
        System.out.println(arr);
    }
    static boolean isAmstrong(String n) {
        int cube = 0;
        for(int i = 0; i < 3; i++) {
            int x = n.charAt(i) - '0';
            cube = cube + (x * x * x);
        }
        return cube == Integer.parseInt(n);
    }
}

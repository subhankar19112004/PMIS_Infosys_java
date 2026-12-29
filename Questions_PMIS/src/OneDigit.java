import java.util.Scanner;

public class OneDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        while(n > 9) {
            int sum = 0;
            int num = n;
            while(num > 0) {
                sum = sum + (num % 10);
                num /= 10;
            }
            n = sum;
        }
        System.out.print(n);
    }
}

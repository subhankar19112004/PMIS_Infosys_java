public class CountAllSeven {
    static int isContainsSeven(String s) {
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            int num = s.charAt(i) - '0';
            if (num == 7) {
                ++count;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int n = 1000;
        int countAll = 0;
        for(int i = 1; i < n; i++) {
            countAll += (isContainsSeven(Integer.toString(i)));
        }
        System.out.println(countAll);
    }
}

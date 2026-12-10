public class PrintOneToN {
    public static void main(String[] args) {
        printNumber(10, 1);
    }
    static void printNumber(int n, int cnt) {
        if(cnt > n) return;
        System.out.println(cnt);
        cnt++;
        printNumber(n, cnt);
    }
}
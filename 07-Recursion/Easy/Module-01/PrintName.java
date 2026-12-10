
public class PrintName {
    public static void main(String[] args) {
        printName("Divyansh", 10, 1);
    }
    static void printName(String name, int n, int cnt) {
        if(cnt > n) return;
        System.out.println(name);
        cnt++;
        printName(name, n, cnt);
    }
}


public class PrintNtoOne {
    public static void main(String[] args) {
        printNum(10);
    }
    static void printNum(int n) {
        if(n < 1) return;
        System.out.println(n);
        n--;
        printNum(n);
        
    }
}

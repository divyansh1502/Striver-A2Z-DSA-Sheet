
public class SumOfnNaturalNumTwo {
    public static void main(String[] args) {
        System.out.println(sumNum(10));
    }
    static int sumNum(int n) {
        if(n == 0) return 0;
        return n + sumNum(n - 1);
    }
}

public class SumOfnNaturalNum {
    public static void main(String[] args) {
        System.out.println(sumNum(10, 0));
    }
    static int sumNum(int n, int sum) {
        if(n == 0) return sum;
        int ans = sum + n;
        return sumNum(n - 1, ans);
    }
}
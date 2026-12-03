package Recursion;

public class SumDigits {
    public static int sum(int n){
        if(n<9){
            return n;
        }
        return n%10 + sum(n/10);
    }

    static void main(String[] args) {
        System.out.println(sum(1));
    }
}

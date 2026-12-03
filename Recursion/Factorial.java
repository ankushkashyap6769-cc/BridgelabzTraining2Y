package Recursion;

public class Factorial {
    public static int fact(int n) {
        if(n<2){
            return 1;
        }
        return n*fact(n-1);
    }

    static void main(String[] args) {
        System.out.println(fact(0));
    }
}

package Recursion;

public class Print1ToN {
    public static int print(int n){
        if(n==0){
            return 1;
        }
        return print(n-1);
    }

    static void main(String[] args) {
        int n = 5;
        System.out.print(print(n));
    }
}

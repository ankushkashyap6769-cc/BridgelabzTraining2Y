package Recursion;

public class ReverseNumber {
    public static int rev(int n){
        if(n<=9){
            return n;
        }
        return (n%10)*10+rev((n/10));
    }

    static void main(String[] args) {
        System.out.println(rev(1478));
    }
}

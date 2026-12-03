package Recursion;

public class CountDigit {
    public static int count(int n){
        if(n<=9){
            return 1;
        }
        return count(n/10)+1;
    }

    static void main(String[] args) {
        System.out.println(count(9));
    }

}

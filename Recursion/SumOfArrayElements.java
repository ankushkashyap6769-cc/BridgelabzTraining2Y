package Recursion;

public class SumOfArrayElements {
    public static int arraySum(int[] arr, int n){
        if(n==0){
            return 0;
        }
        return arr[n-1]+arraySum(arr, n-1);
    }

    static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int n = arr.length;
        System.out.println(arraySum(arr, n));
    }
}

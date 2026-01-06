import java.util.Arrays;

class Task5 {
    public static void main(String[] args) {
        int[] arr = {7, 2, 9, 4, 1, 5};
        int K = 3;

        Arrays.sort(arr);

        if (K > 0 && K <= arr.length) {
            System.out.println(K + "th smallest element is: " + arr[K - 1]);
        } else {
            System.out.println("Invalid K value");
        }
    }
}
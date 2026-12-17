public class InsertionSort {

    public static void sorting1(int arr[]) {
        for (int i = arr.length - 2; i >= 0; i--) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[j - 1]) {
                    int t = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = t;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = { 23, 3, 4, 56, 6 };
        sorting1(arr);

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }

    public static void sorting(int arr[]) {
        for (int i = 1; i <= arr.length - 1; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
            }
        }

    }
}
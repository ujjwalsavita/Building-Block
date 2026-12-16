// selection sort

public class SelectionSort {
    public static void main(String[] args) {
        int []arr = {3,4,52,3,5,6,7,75,4,6,7,8,8,89,9,9};

        // Arrays.sort(arr);

        sorting(arr);
        for(int x : arr){
            System.out.print(x + " ");
        }
    }

    public static void sorting(int []arr){
        for(int i = 0; i < arr.length; i++){
            int minIdx = i;

            for(int j = i + 1; j < arr.length; j++){
                if(arr[minIdx] < arr[j]){
                    minIdx = j;
                }
            }

            int t = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = t;
        }
    }
}

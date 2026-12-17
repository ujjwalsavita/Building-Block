public class MergeTwoSortedArray1 {
    public static void main(String[] args) {
        int []arr1 = {2,2,3,4,5,5,6,6,7,7,8,8,9};
        int []arr2 = {3,3,3,4,4,5,5,5,6,6,6,7,7,7,8,8,9,80,81,82,88,99,99,110};

        int []result = new int[arr1.length + arr2.length];

        for(int i = 0; i < arr1.length;i++){
            result[i] = arr1[i];
        }

        for(int j = 0 ; j  < arr2.length;j++){
            result[arr1.length + j] = arr2[j];
        }

        sorting(result);

        for(int x : result){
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

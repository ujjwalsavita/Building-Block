public class QuickSort{
    public static void main(String[] args) {
        int[]arr = {5,4,3,3,4,6,7,8,64,3,33,2,3,54,6,8,8,8,53,3,7,8};


        quickSort(arr, 0, arr.length - 1);

        for(int x : arr){
            System.out.print(x + " ");
        }
    }

    public  static  void quickSort(int []arr, int st, int end){
        if(st > end)return ;

        int idx = indexFinder(arr, st, end);

        quickSort(arr, st, idx - 1);
        quickSort(arr, idx + 1, end);
    }

    public  static int indexFinder(int []arr, int st, int end){
        int x = arr[end];
        int i = st;

        for(int j = st; j < end; j++){
            if(arr[j] < x){
                int t = arr[j];
                arr[j] = arr[i];
                arr[i] = t;

                i++;
            }
        }

        int t = arr[end];
        arr[end] = arr[i];
        arr[i] = t;

        return i;
    }
}
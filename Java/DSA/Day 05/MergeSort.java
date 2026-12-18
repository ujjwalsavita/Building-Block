public class MergeSort{
    public static void main(String[] args) {
        int []arr = {4,4,6,7,88,4,33,4,67,8,99,900,0,00,0,9,3,10};

        mergeSort(arr, 0, arr.length -1);

        for(int x : arr){
            System.out.print(x + " ");
        }
    }

    public  static  void mergeSort(int []arr, int st, int end){
        // System.out.println("hello");
        if(st >= end) return ;

        int mid = st + (end - st)/ 2;

        //chintu ji
        mergeSort(arr, st, mid); 
        
        //mintu ji
        mergeSort(arr, mid+1, end);


        mergeTwoSortedArray(arr, st, mid, end);

    }
    public  static  void mergeTwoSortedArray(int []arr, int st, int mid, int end){
        int n1 = mid - st + 1;
        int left[] = new int[n1];
        
        int n2 = end - mid;
        int right[] = new int[n2];

        for(int i = 0; i < n1;i++){
            left[i] = arr[st+i];
        }

        for(int j = 0 ; j < n2; j++){
            right[j] = arr[mid+1 + j];
        }

        int i = 0;
        int j = 0;
        int k = st;

        while(i < n1 && j < n2){
            if(left[i] <= right[j]){
                arr[k] = left[i];
                i++;
            }
            else{
                arr[k] = right[j];
                j++;
            }
            k++;
        }
        
        while(i < n1){
            arr[k] = left[i];
            k++;
            i++;
        }

        while(j < n2){
            arr[k] = right[j];
            k++;
            j++;
        }
    }
}
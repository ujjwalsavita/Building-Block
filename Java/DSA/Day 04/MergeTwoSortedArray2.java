public class MergeTwoSortedArray2 {
    public static void main(String[] args) {
        int []arr1 = {2,2,3,4,5,5,6,6,7,7,8,8,9};
        int []arr2 = {3,3,3,4,4,5,5,5,6,6,6,7,7,7,8,8,9,80,81,82,88,99,99,110};

        int []result = new int[arr1.length + arr2.length];

        int n = arr1.length;
        int m = arr2.length;

        int i = 0;
        int j = 0;

        int k = 0;
        while((i < n) && (j < m)){
            if(arr1[i] <= arr2[j]){
                result[k] = arr1[i];
                i++;
            }
            else{
                result[k] = arr2[j];
                j++;
            }
            k++;
        }
    
        while(i < n){
            result[k]= arr1[i];
            k++;
            i++;
        }

        while (j < m) {
            result[k] = arr2[j];
            k++;
            j++;
        }

        for(int x : result){
            System.out.print(x + " ");
        }
    }

}

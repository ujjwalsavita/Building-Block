public class IsArraySorted{
    public static void main(String ar[]){
        // int []arr ={2,3,4,4,4,4,5,5,6,66,77,77}; // sorted hai Non Decreasing

        // int t  = 0;
        // for(int i = 0; i < arr.length - 2;i ++){
        //     if(arr[i] > arr[i+1]){
        //         System.out.println("Array is not sorted");
        //         t = 1;
        //         break;
        //     }
        // }
        // if(t == 0){

        //     System.out.println("array is sorted");
        // }



        int brr[] ={12,11,10,9,8,7,6,5,5,4};
        int t  = 0;
        for(int i = 0; i < brr.length - 2;i ++){
            if(brr[i] < brr[i+1]){
                System.out.println("Array is not sorted");
                t = 1;
                break;
            }
        }
        if(t == 0){

            System.out.println("array is sorted");
        }
    }
}
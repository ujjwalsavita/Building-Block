public class ReverseOfTheArray{
    public static void main(String[] args) {
        int[] arr =  {8,4,4,4,4,4,4,2,21,1,2,4,57,7,8,89,9};
        
        // print the array in reverse order
        // for(int i = arr.length - 1; i >= 0; i--){
        //     System.out.print(arr[i] + " ");
        // }

        //TASK 2 - METHOD 1
        // System.out.println("Revese order");
        // int[] brr =new int[arr.length];
        // int j = 0;
        // for(int i = arr.length - 1; i >= 0; i--){
        //     brr[j] = arr[i];
        //     j++;
        // }
        // for(int x : brr){
        //     System.out.print(x +" ");
        // }


        // TASK 2 - METHOD 2
        int st = 0; // chintu ji 0th index
        int end = arr.length - 1; // mintu ji last index me hai
        while(st <= end){
            int t = arr[st];
            arr[st] = arr[end];
            arr[end] = t;
            st++;
            end--;
        }

        for(int x : arr){
            System.out.print(x+ " ");
        }

    }
}
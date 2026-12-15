public class rotateLeftToRight {

    public static void reverse(int st, int end, int[] arr){
        //st =  chintu ji 
        //end =  mintu ji 
        while(st <= end){
            int t = arr[st];
            arr[st] = arr[end];
            arr[end] = t;
            st++;
            end--;
        }
    }
    public static void main(String[] args) {
        int[] arr = {9,6,6,7,7,88,9,65,43,3,56,78,9,9};

        int rotate = 5;
        // int i = 1;
        // while(i <= rotate){
        //     int t = arr[arr.length - 1];

        //     for(int j = arr.length - 1; j >= 1; j--){
        //         arr[j] = arr[j - 1]; 
        //     }

        //     arr[0] = t;
            
        //     i++;
        // }

        // full reverse
        reverse(0, arr.length -1, arr);

        // 0 to k -1 th
        reverse(0, rotate - 1, arr);

        // k to n - 1 th()
        reverse(rotate, arr.length - 1, arr);

        for(int x :  arr){
            System.out.print(x+" ");
        }
    }
}

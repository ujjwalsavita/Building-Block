public class rotateRightToLeft {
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

        
        // 0 to k -1 th
        reverse(0, rotate - 1, arr);
        
        // k to n - 1 th()
        reverse(rotate, arr.length - 1, arr);
        
        // full reverse
        reverse(0, arr.length -1, arr);
        
        for(int x :  arr){
            System.out.print(x+" ");
        }
    }   
}

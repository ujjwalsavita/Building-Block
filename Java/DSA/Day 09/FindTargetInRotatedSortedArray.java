public class FindTargetInRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr = {4,5,6,7,8,9,10,1,2,3};
        //Rotated Sorted Array
        
        int target = 2;
        
        int ans = binarySearch(arr, target);
        System.out.println(ans);
    }

    public  static int  binarySearch(int[]arr, int t){
        int st = 0;
        int end = arr.length-1;

        int ans = -1;

        while(st <= end){
            int mid = st + (end - st)/2;

            if(arr[mid] == t){
                ans = mid;
                return ans;
            }
            else if(arr[mid] <= arr[end]){
                if((arr[mid] <= t) && (t <= arr[end])){
                    st = mid + 1;
                }
                else{
                    end= mid - 1;
                }
            }
            else{
                if(arr[st] <= t && t<= arr[mid]){
                    end = mid - 1;
                }
                else{
                    st = mid + 1;
                }
            }
        }
        
        
        return ans;
    }

}

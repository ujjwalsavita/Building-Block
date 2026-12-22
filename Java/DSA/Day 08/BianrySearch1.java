public class BianrySearch1 {
    public static void main(String[] args) {
        int []arr = {123,122,102,102,102,102,102,65,48,46};
        int target = 102;

        // int[] arr = new int[];

        // int ans = binarySearch(arr, target);

        int ans_first = binarySearchFirstOccu(arr, target);

        int ans_last = binarySearchLastOccu(arr, target);
        System.out.println(ans_first);
        System.out.println(ans_last);

    }

    public static int binarySearchLastOccu(int []arr, int target){
        int ans = -1;

        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st)/2;

            if(arr[mid] == target){
                ans = mid;
                st = mid + 1;
            }
            else if(arr[mid] > target){
                st = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }

        return ans;
    }

    // *****************************
    public static int binarySearchFirstOccu(int []arr, int target){
        int ans = -1;

        int st = 0;
        int end = arr.length - 1;

        while (st <= end) {
            int mid = st + (end - st)/2;

            if(arr[mid] == target){
                ans = mid;
                end = mid - 1;
            }
            else if(arr[mid] > target){
                st = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }

        return ans;
    }

    //*******************************************
    // public static int binarySearchFirstOccu(int []arr, int target){
    //     int ans = -1;

    //     int st = 0;
    //     int end = arr.length - 1;

    //     while (st <= end) {
    //         int mid = st + (end - st)/2;

    //         if(arr[mid] == target){
    //             ans = mid;
    //             end = mid - 1;
    //         }
    //         else if(arr[mid] > target){
    //             st = mid + 1;
    //         }
    //         else{
    //             end = mid - 1;
    //         }
    //     }

    //     return ans;
    // }
    // public static int binarySearchFirstOccu(int []arr, int target){
    //     int ans = -1;

    //     int st = 0;
    //     int end = arr.length - 1;

    //     while (st <= end) {
    //         int mid = st + (end - st)/2;

    //         if(arr[mid] == target){
    //             ans = mid;
    //             end = mid - 1;
    //         }
    //         else if(arr[mid] > target){
    //             st = mid + 1;
    //         }
    //         else{
    //             end = mid - 1;
    //         }
    //     }

    //     return ans;
    // }
    // public static int binarySearch(int []arr, int target){
    //     int ans = -1;

    //     int st = 0;
    //     int end = arr.length - 1;

    //     while (st <= end) {
    //         int mid = st + (end - st)/2;

    //         if(arr[mid] == target){
    //             ans = mid;
    //             break;
    //         }
    //         else if(arr[mid] > target){
    //             st = mid + 1;
    //         }
    //         else{
    //             end = mid - 1;
    //         }
    //     }

    //     return ans;
    // }
}

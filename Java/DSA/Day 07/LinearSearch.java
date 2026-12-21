import java.util.ArrayList;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr = { 4, 4, 5, 6, 7, 89, -1, 4, 3, 89, 2, 7, 8, 9, 0, 78, 89 };

        int target = 89;

        // question: 1 :: first and last occurance of element
        // int ans = linearSearch(arr, target);

        // collect all occurance of a target*******
        // ArrayList<Integer> ans = linearSearch(arr, target);
        // System.out.println(ans);
        // System.out.println(ans.size());

        // collect first and last occurance at once.
        int[] ans = linearSearch(arr, target);
        System.out.println(ans[0]);
        System.out.println(ans[1]);

    }


    // public static int linearSearch(int []arr, int target){
    // // int ans = -1;

    // for(int i= 0; i < arr.length; i++){
    // if(arr[i] == target){
    // // ans = i;
    // // break;
    // }
    // }
    // return ans;
    // }

    // public static ArrayList<Integer> linearSearch(int []arr, int target){
    // ArrayList<Integer> list = new ArrayList<>();

    // for(int i= 0; i < arr.length; i++){
    // if(arr[i] == target){
    // list.add(i);
    // }
    // }
    // return list;
    // }

    public static int[] linearSearch(int[] arr, int target) {
        int fi = -1;
        int last = -1;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                if (fi == -1) {
                    fi = i;
                }

                last = i;
                count++;
            }
        }
        // {fist, last} ->
        // target is not found{-1,-1}
        if (count == 0)
            return new int[] { -1, -1 };

        // single ->{ith, -1};
        if (count == 1)
            return new int[] { fi, -1 };

        // {ith, jth};
        return new int[] { fi, last };
    }

}
import java.util.*;

public class HashSet_ {
    public static void main(String[] args) {
        Integer arr[] = {2,3,4,5,6,7,9,63,21,3,5,9,8,8,0,3,6,5,3,2,1};

        Set<Integer> set = new HashSet<>();
        for(int x :  arr){
            set.add(x);
        }
        System.out.println(set.size());


        // for(int i = 0; i < arr.length; i++){
        //     if(arr[i] == -1) continue;

        //     for(int j = i + 1; j< arr.length; j++){


        //         if(arr[i] == arr[j]){
        //             arr[j] = -1;
        //         }
        //     }
        // }

        // int count = 0;
        // for(int x : arr){
        //     if(x != -1) count++;
        // }

        // System.out.println(count);




    }
}
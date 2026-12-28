import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MappingKeyAndValue {
    public static void main(String[] args) {
        int []arr = {2,3,3,4,5,5,6,7,7,2,8,9,9,9,0,0,2,8,64,32,2,2,3,4,3,6,7,89,2};
        HashMap<Integer, Integer> map = new HashMap<>();
        // HashSet<Integer> set = new HashSet<>();
        // for(int x : arr){
        //     set.add(x);
        // }
        // for(int x : set){
        //     System.out.println(x);
        // }
        // System.out.println();

        for(int x : arr){
            // map.getOrDefault(x, 0)  + 1
            map.put(x, map.getOrDefault(x, 0)  + 1);
        }

        // for(Map.Entry<Integer,Integer> x : map.entrySet()){
        //     System.out.println(x.getKey()+" "+ x.getValue());
        // }

        // for(int x : map.keySet()){
        //     System.out.println(x);
        // }
        
        for(int x : map.values()){
            System.out.println(x);
        }
        
        // for(int i = 0; i < arr.length; i++){
            
        //     int count = 0;
        //     for(int j = 0; j < arr.length; j++){
            //         if(arr[i] == arr[j]) count++;
            //     }
            //     System.out.println(arr[i] + " "+ count);
            //     // count++;
            
            // }
            


    }
}

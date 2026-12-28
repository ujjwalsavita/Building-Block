import java.util.HashSet;

public class UniqueSet{
    public static void main(String[] args) {
        int []arr = {2,3,3,3,4,54,67,78,898,9,9,909,90,0,0,0};
        HashSet<Integer> set = new HashSet<>();

        for(int x : arr){
            set.add(x);
        }


        for(int x : set){
            System.out.println(x);
        }


    }
}



// 0
// 2
// 898
// 3
// 67
// 4
// 54
// 9
// 90
// 909
// 78
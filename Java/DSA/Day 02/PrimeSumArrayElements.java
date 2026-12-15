import java.util.Scanner;

public class PrimeSumArrayElements {
    static int sumCal = 0;

    public static void main(String[] args) {
        int[] arr =new int[5];

        System.out.println("Enter 5 elements into the array ");
        funcEntry(0,5,arr);

        System.out.println("Entered Elements are : ");
        funcPrint(0,5, arr);

        // int sum = primeSumFinder(0, 5, arr);
        primeSumFinder(0, 5, arr);
        System.out.println("sum of all prime number is "+ sumCal);
    }   

    public static  void funcEntry(int s, int e, int []arr){
        if(s == e) return ;
        Scanner sc = new Scanner(System.in);
        
        arr[s] = sc.nextInt();
        funcEntry(s+ 1, e, arr);
    }

    public static void funcPrint(int s, int e, int[]arr){
        if(s == e) return ;

        System.out.print(arr[s]+" _");
        funcPrint(s+1, e, arr);
    }

    public static void primeSumFinder(int s, int e, int[]arr){
        if(s == e) return ;

        if(checkPrime(arr[s])){
            System.out.println("yes");
            sumCal += arr[s];
        }
        else{
            System.out.println("no");
        }

        primeSumFinder(s+1, e, arr);
    }

    public static boolean checkPrime(int x){
        for(int i=2; i*i <= x; i++){
            if(x % i == 0) return false;
        }

        return true;
    }
}

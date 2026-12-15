import java.util.Scanner;

public class FirstArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int brr[] = { 2, 3, 4, 5, 6, 7, 8, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 8, 6, 6, 6, 6, 66, 6, 6, 6, 9, 6, 3,
        //         4, 5, 6, 7, 8, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 8, 6, 6, 6, 6, 66, 6, 6, 6, 3, 4, 5, 6, 7, 8, 6,
        //         6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 8, 6, 6, 6, 6, 66, 6, 6, 6, 3, 4, 5, 6, 7, 8, 6, 6, 6, 6, 6, 6, 6,
        //         6, 6, 6, 6, 6, 6, 8, 6, 6, 6, 6, 66, 6, 6, 6, 3, 4, 5, 6, 7, 8, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6,
        //         8, 6, 6, 6, 6, 66, 6, 6, 6 };
        // System.out.println(brr.length);

        // System.out.println(brr[0]);
        // System.out.println(brr[1]);
        // System.out.println(brr[2]);
        // System.out.println(brr[3]);
        // System.out.println(brr[4]);
        // System.out.println(brr[6]);

        // with the help of loop
        // int count = 0;
        // for (int i = 0; i <= brr.length - 1; i++) {

        //     if(i % 2 == 0){
        //         System.out.println(brr[i]);
        //         count++;
        //     }
        // }
        // System.out.println(count);



        // EXAMPLE 2
        int[] arr= new int[5];
        System.out.println(arr.length);
        System.out.println("Enter 5 elements into the array");
        for(int i = 0 ; i < arr.length ; i++){
            // System.out.println(arr[i]);
            arr[i] = sc.nextInt();
            
        }
        int sum = 0;
        int prod =  1;
        int maximum = Integer.MIN_VALUE;
        int minimum = Integer.MAX_VALUE;
        for(int i = 0 ; i < arr.length ; i++){
            // System.out.println(arr[i]); 

            sum = sum + arr[i];
            prod = prod * arr[i];

            if(maximum < arr[i]){
                maximum = arr[i];
            }

            if(minimum > arr[i]){
                minimum = arr[i];
            }
        }

        System.out.println("sum" +sum);
        System.out.println("prod" +prod);
        System.out.println("maximum"+maximum);
        System.out.println("minimum"+minimum);

        for(int i = arr.length - 1; i >= 0; i--){
            System.out.println(arr[i]);
        }



        // boolean[] crr = new boolean[8];
        // System.out.println(crr.length);
    }
}
import java.util.Scanner;
public class NumberSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if(n == 0){
            System.out.println("product is zero");
            return;
        }

        int product = 1 ;
        while(n > 0){
            int last = n % 10; // last digit mil jati hai
            // if(last == 0) {
            //     System.out.println("product is zero");
            //     return ;
            // }
            n = n / 10; // last digit remove ho jati hai

            product = product * last;
            if(last == 0)break;
        }

        System.out.println(product);




        // int n = 9922;
        // FIND THE SUM OF DIGITS OF A NUMBER
        // int n = sc.nextInt();
        // int sum = 0;

        // while(n > 0){
        //     int last = n % 10; // last digit mil jati hai
        //     n = n / 10; // last digit remove ho jati hai

        //     sum = sum + last;
        // }

        // System.out.println(sum);
    }
}

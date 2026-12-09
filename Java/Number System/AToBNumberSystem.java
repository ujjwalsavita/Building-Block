import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;

public class AToBNumberSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number and its base ");
        int num = sc.nextInt();
        int base = sc.nextInt();

        System.out.println("Enter the number of Base in which you want to convert");
        int targerBase = sc.nextInt();
        int newNum = 0;

        int pow = 1;
        int decimal = 0;
        while (num > 0) {
            int last = num % 10;
            
            decimal =  decimal + last * pow;
            pow  = pow * base;

            num = num / 10;
        }


        int pow_ = 1;
        // int binary = 0;

        while(decimal > 0){
            int rem = decimal % targerBase;
            newNum = newNum +rem * pow_;
            pow_ = pow_ * 10;
            decimal = decimal / targerBase;
        }

        System.out.println(newNum);
        

    }
}

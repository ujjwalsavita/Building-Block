import java.util.Scanner;

public class DecimalToA_NumberSystem {
    public static void main(String[] args) {
        // int decimal = 379;
        Scanner sc= new Scanner(System.in);
        int decimal = sc.nextInt();
        int base = sc.nextInt();
        int pow = 1;
        int binary = 0;

        while(decimal > 0){
            int rem = decimal % base;
            binary = binary +rem * pow;
            pow = pow * 10;
            decimal = decimal / base;
        }
        System.out.println("Binary number is "+ binary);
    }
}

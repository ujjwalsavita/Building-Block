import java.util.Scanner;

public class BinaryExponent {
    public static int power(int x, int y){
        int product = 1;
        for(int i = 1; i <= y ;i++){
            product = product * x; 
        }
        return product;
    }

    public  static  int powerR(int x, int y){
        if(y == 0) return 1;

        return x * powerR(x, y-1);
    }


    public static  int powerRR(int x, int y){
        if(y == 0) return 1;

        int half = powerRR(x, y/2);
        if(y % 2 == 0){
            return half*half;
        }
        
        return  half*half*x;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int x = s.nextInt();
        int y = s.nextInt();

        int pow = power(x,y);
        System.out.println(pow);

        int pow2 = powerR(x, y);
        System.out.println(pow2);

        int pow3 = powerRR(x,y);
        System.out.println(pow3);


        System.out.println((int)Math.pow(3, 10));
        s.close();
    }
}

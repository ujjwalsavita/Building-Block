import java.util.Scanner;

public class HollowPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = 9;
        int n = sc.nextInt();

        for(int i = 1; i <= n ;i++){
            // space
            for(int s = 1; s <= n-i; s++){
                System.out.print("  ");
            }

            // pattern
            for(int j = 1; j <= 2*i -1; j++){
                if(i == n || j == 1 || j == 2*i -1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            // Line break;
            System.out.println();
        }

        sc.close();
    }
}

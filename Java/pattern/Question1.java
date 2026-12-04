import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of row and colms");
        int n = sc.nextInt(); // no of monitor
        int m = sc.nextInt(); // no of students

        for(int i = 1; i <= n ; i++){
            for(int j = 1; j <= m ;j++){
                if(i == 1 || i == n || j == 2 || j == m-1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        sc.close();
    }    
}

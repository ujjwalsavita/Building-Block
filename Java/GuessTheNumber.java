import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        int n = 762;
        Scanner sc = new Scanner(System.in);

        while(true){
        // for(;;){
            int guess = sc.nextInt();
            int y = sc.nextInt();
            System.out.println(guess + " "+ y);

            if(n == guess){
                System.out.println("we won the game, chalo icecream order karo mere liye");
                break;
            }
            else if(n > guess){
                System.out.println("sir hamara number to bhaut is jada, thoda guess number ko increase kariye");
            }
            else{
                System.out.println("Decrease your number");
            }

        }
        sc.close();
    }
}

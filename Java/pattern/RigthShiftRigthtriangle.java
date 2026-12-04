public class RigthShiftRigthtriangle {
    public static void main(String[] args) {
        int n = 8;

        // for(int i = 1; i <= n; i++){
        int i = 1;
        while(i <= n){
            // space 
            // for(int s = 1; s <= n -i ; s++){
            int s = 1;
            while(s <= n-i){
                System.out.print("  ");
                s++;
            }
            // pattern
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            // LineBreak
            System.out.println();

            i++;
        }
    }
}

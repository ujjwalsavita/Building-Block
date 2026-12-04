public  class InvertedLeftShiftRightAngleTriangle {
    public static void main(String[] args) {
        int n = 9;

        for(int i = 1; i <= n ; i++){
            // pattern
            for(int j = 1;j <= n -i +1 ; j++){
                System.out.print("* ");
            }
            // line break;
            System.out.println();
        }
    }
}
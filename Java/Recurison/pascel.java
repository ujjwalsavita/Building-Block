class pascel {


    public static int factorial(int n){
        if(n == 1 || n == 0) return 1;

        return  n * factorial(n-1);
    }

    public  static int nCr(int n, int r){
        int x = factorial(n);
        int y = factorial(r);
        int z = factorial(n - r);

        return  x / (y * z);

    }
    public static void main(String[] args) {
        int n = 7;
        for(int i = 0; i < n; i++){
            for(int j = 1; j < n-i-1; j++){
                System.out.print(" ");
            }


            for(int j = 0; j <= i; j++){
                System.out.print(nCr(i, j));
            }

            System.out.println();
        }
    }
}
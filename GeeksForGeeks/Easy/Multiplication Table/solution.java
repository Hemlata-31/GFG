import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        int multiple = 1;
        for(int i = 1; i <= 10; i++){
            multiple = n * i;
            System.out.print(multiple+" " );
        }
    }
}
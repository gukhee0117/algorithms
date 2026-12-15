import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] list = new int[N];

        for(int i=1;i<=M;i++){
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();
            int ball = sc.nextInt();
            for(int j=num1;j<=num2;j++){
                list[j-1]=ball;
            }


        }
        for (int j : list) {
            System.out.print(j);
            System.out.print(" ");
        }

    }
}
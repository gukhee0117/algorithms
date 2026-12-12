import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();
        int w = sc.nextInt();
        int h = sc.nextInt();

        int right = w-x;
        int up = h-y;
        int n = Math.min(x,right);
        int t = Math.min(y,up);

        System.out.println(Math.min(n,t));


    }
}
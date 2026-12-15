import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int min=1;
        int max = 1;
        for(int i=1;i<=a;i++){
            if(a%i==0&&b%i==0){
                min=i;
            }
            max=(a*b)/min;
        }
        System.out.println(min);
        System.out.println(max);
    }
}
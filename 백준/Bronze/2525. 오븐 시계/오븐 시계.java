import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        int hour=0;
        int minute=0;
        if(B+C <60){
            minute = B+C;
        }
        else if (B+C>=60){
            A = A+(B+C)/60;
            minute = (B+C)%60;

            if(A>=24){
                A=A%24;
            }

        }
        System.out.println(A + " " +minute );

    }
}
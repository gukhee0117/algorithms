import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int newN = 0;
        int count =1;
        int f = N%10;
        int l = (N/10) + f;
        if(l>=10){
            l= l%10;
        }
        while(true){
           newN = (f*10)+l;
            if(newN <10){
                f=newN;
            }
            else{
                f = newN%10;
            }

            l = (newN/10)+f;
            if(l>=10){
                l= l%10;
            }
            if(N==newN){
                break;
            }

            count++;

        }
        System.out.println(count);
    }
}
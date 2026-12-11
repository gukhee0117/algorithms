import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int A = sc.nextInt();
        int B = sc.nextInt();
        int V = sc.nextInt();
        int total = 0;
        int count =0;
        total = V-A;
        if(total%(A-B)==0){
            count = total/(A-B)+1;
        }
        else{
            count = total/(A-B)+2;
        }
        System.out.println(count);
    }
}
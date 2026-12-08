import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int count=0;
        int[] list = new int[N];

        for(int i=0;i<N;i++){
            int num = sc.nextInt();
            list[i] = num;
        }
        int x = sc.nextInt();
        for(int i=0;i<N;i++){

            if(list[i]==x){
                count++;
            }
        }
        System.out.println(count);
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] x=new int[1001];
        int[] y=new int[1001];

        for(int i=0;i<3;i++){
            int numx = sc.nextInt();
            int numy = sc.nextInt();
            x[numx] +=1;
            y[numy] +=1;
        }

        for(int i=0;i<x.length;i++){
            if(x[i]==1){
                System.out.print(i);
            }

        }
        for(int i=0;i<x.length;i++){
            if(y[i]==1){
                System.out.println(" " + i);
            }

        }

    }
}
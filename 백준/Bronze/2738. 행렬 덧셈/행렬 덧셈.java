import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] listA = new int[N][M];
        int[][] listB = new int[N][M];
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                 listA[i][j]=sc.nextInt();
            }

        }
        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                listB[i][j]=sc.nextInt();
            }

        }

        for(int i=0;i<N;i++){
            for(int j=0;j<M;j++){
                System.out.print(listA[i][j]+listB[i][j]);
                System.out.print(" ");
            }
            System.out.println();

        }
    }
}
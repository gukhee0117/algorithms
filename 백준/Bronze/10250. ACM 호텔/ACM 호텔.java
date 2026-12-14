import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();


        for(int i=0;i<T;i++){
                int H = sc.nextInt();
                int W = sc.nextInt();
                int N = sc.nextInt();

                int[][] list = new int[H][W];

                for(int j=0;j<W;j++){

                    for(int k=0;k<H;k++){
                        list[k][j]=N;
                        N--;
                        if(N==0){
                            System.out.print(k+1);
                            if(j+1<10){
                                System.out.print("0"+(j+1));
                            }else {
                                System.out.print(j+1);
                            }
                            System.out.println();
                            break;
                        }
                    }
                    if(N<1){
                        break;
                    }
                }


        }
    }
}
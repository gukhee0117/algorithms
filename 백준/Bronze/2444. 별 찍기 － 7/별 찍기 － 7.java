import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        for(int i=0;i<2*N-1;i++){

                if(N-i>0){
                    for(int j=1;j<=N+i;j++){
                        if(j<N-i){
                            System.out.print(" ");
                        }
                        else {
                            System.out.print("*");
                        }
                    }
                }
            else if(N-i<=0){

                for(int j=1;j<=3*N-i-2;j++){
                    if(j<=i-N+1){
                        System.out.print(" ");
                    }
                    else{
                        System.out.print("*");
                    }
                }
            }
            System.out.println();
        }
    }
}
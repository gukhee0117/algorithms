import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int max = 0;
        int [][] list = new int[9][9];

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                list[i][j]=sc.nextInt();
                max = Math.max(max,list[i][j]);
            }
        }
        System.out.println(max);

        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(list[i][j]==max){
                    System.out.print(i+1);
                    System.out.println(" "+ (j+1));
                }
            }
        }

    }

}
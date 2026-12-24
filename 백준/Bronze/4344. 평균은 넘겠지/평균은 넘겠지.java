import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int C = sc.nextInt();

        double avg = 0.0;

        for(int i=0;i<C;i++){
            int sum = 0;
            int count =0;
            int N = sc.nextInt();
            int[]list = new int[N];
            for(int j=0;j<N;j++){
                list[j] = sc.nextInt();
                sum+=list[j];

            }
            avg = (double)sum/N;
            for(int j=0;j<N;j++){
                //평균보다 높은 학생수 구하기
                if(list[j]>avg){
                    count++;
                }

            }

            System.out.printf("%.3f",(double)count/N*100);
            System.out.println("%");

        }
    }
}
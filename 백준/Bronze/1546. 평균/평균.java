import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        double max =0;
        double sum=0;
        double avg = 0;
        double [] list = new double[N];
        for(int i=0;i<N;i++){
            list[i]=sc.nextDouble();
            max = Math.max(max,list[i]);
        }
        for(int i=0;i<N;i++){
            list[i] = list[i]/max*100;

            sum += list[i];
            avg = sum/N;
        }
        System.out.println(avg);

    }
}

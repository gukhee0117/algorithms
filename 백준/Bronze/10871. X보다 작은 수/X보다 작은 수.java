import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int X = sc.nextInt();
        int[] A= new int[N];
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<N;i++){
            A[i]=sc.nextInt();
            if(A[i]<X){
                list.add(A[i]);
            }
        }
        for(int i=0;i<list.toArray().length;i++){
            System.out.print(list.get(i)+ " ");
        }
    }
}
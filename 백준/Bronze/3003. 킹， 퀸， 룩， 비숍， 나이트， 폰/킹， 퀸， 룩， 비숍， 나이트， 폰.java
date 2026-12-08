import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int king=1;
        int queen=1;
        int look = 2;
        int be = 2;
        int night = 2;
        int ph = 8;
        int i_k = sc.nextInt();
        int i_q = sc.nextInt();
        int i_l = sc.nextInt();
        int i_b = sc.nextInt();
        int i_n = sc.nextInt();
        int i_p = sc.nextInt();
        System.out.print(king-i_k + " ");
        System.out.print(queen-i_q+" ");
        System.out.print(look-i_l+ " ");
        System.out.print(be-i_b+ " ");
        System.out.print(night-i_n+ " ");
        System.out.print(ph-i_p);

    }
}
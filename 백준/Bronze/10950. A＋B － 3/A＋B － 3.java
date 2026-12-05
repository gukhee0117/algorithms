import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();
        int[] nums = new int[T];
        int sum = 0;
        for(int i=0;i<T;i++){
            int A = sc.nextInt();
            int B = sc.nextInt();
            sum = A+B;
            nums[i] = sum;
        }
        for(int i=0;i<T;i++){
            System.out.println(nums[i]);
        }

    }
}
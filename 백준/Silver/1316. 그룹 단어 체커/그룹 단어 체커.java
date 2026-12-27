import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int count = 0;

        for (int i = 0; i < N; i++) {

            String v = sc.next();
            v = v.toUpperCase();
            String[] slist = v.split("");

            int[] list = new int[26];
            for(int j=0;j< slist.length;j++){
                int index = slist[j].charAt(0) - 'A';
                if (j == 0) {
                    list[index] += 1;
                }
                if (j >= 1) {
                    if (list[index] != 0) {
                        if (slist[j].equals(slist[j - 1])) {
                            list[index] += 1;
                        } else if(!slist[j].equals(slist[j - 1])) {
                            count++;
                            break;
                        }
                    }else{
                        list[index] +=1;
                    }


                }
            }


        }
        System.out.println(N-count);
    }
}

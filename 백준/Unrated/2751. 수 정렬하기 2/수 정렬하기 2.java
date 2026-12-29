import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        int[] list = new int[1000001];
        int[] mlist = new int[1000001];
        for(int i=0;i<N;i++){
             int num = sc.nextInt();
             if(num<0){
                 mlist[Math.abs(num)] +=1;
             }
             else{
             list[num] +=1;
             }

        }
        for(int i=mlist.length-1;i>0;i--){
            if(mlist[i]!=0){
                System.out.println("-"+i);
            }
        }
        for(int i=0;i<list.length;i++){
            if(list[i]!=0){
                System.out.println(i);
            }
        }


    }
}
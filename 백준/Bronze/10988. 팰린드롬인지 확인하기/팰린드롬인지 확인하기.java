import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String voc = sc.next();
        int t = 0;
        int f = 0;

        for(int i=0; i<voc.length()/2;i++){
            if(voc.charAt(i)==voc.charAt(voc.length()-i-1)){
                t+=1;
            }
            else{
                f+=1;
            }
        }
        if(f==0){
            System.out.println(1);
        }else{
            System.out.println(0);
        }
    }
}
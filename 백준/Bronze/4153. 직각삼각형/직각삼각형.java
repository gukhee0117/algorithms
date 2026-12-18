import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int a =1;
        int b = 1;
        int c = 1;

        while(a+b+c!=0){
        boolean isTrangle = false;
             a =sc.nextInt();
             b = sc.nextInt();
             c = sc.nextInt();
             if(a+b+c==0){
                 break;
             }
             int l = Math.max(Math.max(a,b),c);

             if(a==l){
                 if(b*b+c*c==a*a){
                     isTrangle = true;
                 }
             }
             else if(b==l){
                 if(a*a+c*c==b*b){
                     isTrangle=true;
                 }
             }
             else if(c==l){
                 if(a*a+b*b==c*c){
                     isTrangle=true;
                 }
             }

            if(isTrangle){
                System.out.println("right");
            }
            else{
                System.out.println("wrong");
            }

        }
    }
}
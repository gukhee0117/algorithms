import java.io.*;
import java.util.Arrays;


public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());


            String[] list = new String[N];
        for(int i=0;i<N;i++){
            list[i]  = br.readLine();
        }
        Arrays.sort(list,(a,b)->{
            if(a.length()-b.length()==0){
                return a.compareTo(b);
            }
            return a.length() - b.length();
        });

        for(int i=0;i<N;i++){
            if(i==0){
                System.out.println(list[i]);
            }

             if(i>0){
                if(!list[i].equals(list[i-1])){
                    System.out.println(list[i]);
                }
            }

        }


    }
}
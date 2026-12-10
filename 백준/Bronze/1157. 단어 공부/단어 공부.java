import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int max =0;
        int count = 0;
        int index=0;
        s= s.toUpperCase();
        char c = s.charAt(0);
        int[] list = new int[26];
        for(int i=0;i<s.length();i++) {
            list[s.charAt(i) - 'A'] += 1;
            max = Math.max(list[s.charAt(i) - 'A'], max);
            
        }
        for(int i=0;i<list.length;i++){
            if(max==list[i]){
                count++;
                if(count==1){
                  
                    index=i+65;
                    c = (char)index;
                }
            }
            
        }

        if(count!=1) {
            System.out.println("?");
        }
        else {
            System.out.println(c);
        }
    }
}
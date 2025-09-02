import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Alldivisors {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        List<Integer> a = new ArrayList<>();
        for(int i=1;i<=(int)(Math.sqrt(n));i++){
            if(n%i==0){
                a.add(i);
                if(n/i!=i){
                    a.add(n/i);
                }
            }
        }
        a.sort(null);
        for(Integer i:a){
            System.out.print(i + " ");
        }
    }
}

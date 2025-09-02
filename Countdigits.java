import java.util.Scanner;

public class Countdigits {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int i = n;
        int count=0;

        while(i>0){
            int lastdigit = i%10;
            if(lastdigit==0){
                i = i/10;
                continue;
            }
            else if(n%lastdigit == 0){
                count++;
            }
            i = i/10;
        }
        System.out.println(count);
        scan.close();
    }
}

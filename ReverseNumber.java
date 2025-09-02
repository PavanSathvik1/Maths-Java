import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int num = 0;
        while(n>0){
            int lastdigit = n%10;
            n = n/10;
            num = (num*10) + lastdigit;
        }
        System.out.println(num);
        scan.close();
    }
}

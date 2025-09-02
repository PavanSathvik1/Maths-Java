import java.util.Scanner;

public class ArmstrongNumbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int sum=0;
        int y =n;
        while (y>0){
            int lastdigit = y%10;
            int lastdigitcube = (int)(Math.pow(lastdigit,3));
            sum = sum + lastdigitcube;
            y = y/10;
        }
        if(n==sum){
            System.out.println(true);
        }
        System.out.println(false);
    }
}

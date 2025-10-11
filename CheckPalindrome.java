import java.util.Scanner;

public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x = scan.nextInt();

        int num = 0;
        int y =0;
        if(x<0){
            System.out.println(false);
        }
        else{
            y=x;
        }
        while(y>0){
            int lastdigit = y%10;
            y = y/10;
            num = (num*10) + lastdigit;
        }
        if(num == x){
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
        scan.close();
        
    }
}


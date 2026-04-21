import java.util.Scanner;

public class sumofN {
    public static void main(String[] args) {
        Scanner pl=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=pl.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum+=i;
    }
        System.out.println("Sum of first " + num + " natural numbers is: " + sum);
    }
}

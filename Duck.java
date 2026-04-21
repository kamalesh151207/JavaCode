import java.util.Scanner;
public class Duck {
    public static void main(String[] args) {
        Scanner ab = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = ab.nextInt();
        int temp = num;
        int count = 0;
        while (temp != 0) {
            if (temp % 10 == 0) {
                count++;
            }
            temp /= 10;
        }
        if (count >= 1) {
            System.out.println("The given number is a duck number!!");
        } else {
            System.out.println("The given number is not a duck number.");
        }
    }
}
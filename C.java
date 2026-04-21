import java.util.*;

public class C {
    public static void main(String[] args){
        Scanner ab= new Scanner(System.in);
        int num=ab.nextInt();
        int rev=0;
        int num2=num;
        while(num!=0){
               rev=rev*10+num%10;
               num/=10;
    }
    if(num2==rev){
        System.out.println("The given nuumber is palindrome!!");
    }
    else{
        System.out.println("The given number is not a palindrome number.");
    }
}
}

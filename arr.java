import java.util.*;
public class arr {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[10];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<10;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<10;i++){
            System.out.print(arr[i]+ " ");
        }
    }
}

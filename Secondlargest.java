import java.util.*;
public class Secondlargest {
    public static void main(){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n=sc.nextInt();
        int num[]=new int[n];
        System.out.println("Enter the Elements:");
        for(int i=0;i<n;i++){
            num[i]=sc.nextInt();
        }
        int temp;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
            if(num[i]<num[j]){
                temp=num[i];
                num[i]=num[j];
                num[j]=temp;
            }
        }
    }
        System.out.println("Second largest Element:"+num[1]);
    }
}

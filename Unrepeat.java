import java.util.*;
class Unrepeat {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1 = sc.nextLine();
         char arr[]=s1.toCharArray();
         int count;
         for(int i=0;i<arr.length;i++){
             count=1;
             for(int j=i+1;j<arr.length;j++){
                    if(arr[i]==arr[j]){
                        count++;
                        arr[j]='0';
                    }
            }
             if(count==1&&arr[i]!='0'){
             System.out.print(arr[i]);
             break;
             }
         }
    }
}
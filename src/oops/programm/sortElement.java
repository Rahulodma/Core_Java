package oops.programm;
import java.util.Scanner;
public class sortElement {
    public static void main(String[] rahul){
        System.out.println("Enter ten number");
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[10];
        int temp;
        for(int i=0;i<10;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<10;i++){
            for(int j=i+1;j<10;j++){
                if(arr[j]<arr[i]){
                    temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                }
            }
        }
        for(int i=0;i<10;i++){
            System.out.println(arr[i]);
        }
//        int c=0;
//        int a=sc.nextInt();
//        int b=sc.nextInt();
//        for(int i=1;i<10;i++)
//            if(a>b){
//        c=b;
//        b=a;
//        a=c;
//            }
//        System.out.println(a+" "+b);
    }
}

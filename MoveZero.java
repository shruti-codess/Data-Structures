import java.util.Scanner;

class Operation{
    void move(int[] a){
        int j=0;
        for(int i=0; i<a.length; i++){
            if(a[i]!=0){
                int t=a[i];
                a[i]=a[j];
                a[j]=t;

                j++;
            }
        }
    }
}
public class MoveZero {
    public static void main(String []args){

        Scanner sc=new Scanner(System.in);
        System.out.println("enter size: ");
        int n=sc.nextInt();

        int[] arr= new int[n];
        
        System.out.println("enter etts: ");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        Operation o1= new Operation();
        o1.move(arr);

         System.out.println("array after moving zeroes: ");
         for(int i=0; i<n; i++){
             System.out.println(arr[i]+" " );
         }
         sc.close();
    }
   
}

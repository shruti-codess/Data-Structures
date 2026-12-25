import java.util.Scanner;

class operation{
    public void reverse(char[] s){
        int left=0;
        int right= s.length-1;

        while(right>left){
            char temp=s[left];
            s[left]=s[right];
            s[right]=temp;

            left++;
            right--;
        }
    }
}

public class ReverseString{

    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string: ");
        String input= sc.nextLine();
        char[] s= input.toCharArray();
        //  to convert string ito character array
        
        operation o1=new operation();
        o1.reverse(s);
        System.out.println("reversed string: "+ new String(s));
        // converts the character array back into string
        sc.close();
    }
   
}
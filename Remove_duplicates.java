
class Operation{
    public int remove_dup(int[] a){
       int left=0;
       int right=1;
       
       while(right<a.length)
       {
        if(a[left]!=a[right]){
            left++;
            a[left]=a[right];
        }
        right++;
       }
       return left+1;
    }
}

public class Remove_duplicates {
    public static void main(String []args){
       int[] a= {1,1,2,3,4,4};

       Operation o1=new Operation();
       int k= o1.remove_dup(a);

       System.out.println("unique etts: ");
       for(int i=0; i<k; i++){
        System.out.println(a[i]+" ");
       }
        System.out.println("Number of unique etts: " + k);  
    }
    
}

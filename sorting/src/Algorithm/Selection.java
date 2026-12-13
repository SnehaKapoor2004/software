package Algorithm;

public class Selection {
    public static void main(String[] args) {
       int[] arr={5,4,3,2,1,0};
       int n=arr.length;
       for(int i=0; i<n-1; i++)
       {
           int mini=i;
           for(int j=i+1; j<n; j++)
           {
               if(arr[j]<arr[mini])
               {
                   mini=j;
               }
           }
           int temp=arr[i];
           arr[i]=arr[mini];
           arr[mini]=temp;
       }
       for(int i=0; i<n; i++)
       {
           System.out.print(arr[i] + " ");
       }
    }
}

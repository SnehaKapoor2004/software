package Algorithm;

public class f3_selection {
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1,0};
        int n=arr.length;
        for(int i=0; i<n-i; i++)
        {
            int min=arr[i];
            for(int j=i+1; j<n; j++)
            {
                if(arr[j]<min)
                {
                    min=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[min];
            arr[min]=temp;
        }
        for(int i=0; i<n; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}

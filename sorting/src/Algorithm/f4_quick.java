package Algorithm;

public class f4_quick {
    public static void quick(int[] arr, int l, int h)
    {
        if(l<h)
        {
            int p=parition(arr, l, h);
            quick(arr, l, p-1);
            quick(arr, p+1, h);
        }
    }
    public static int parition(int[] arr, int l, int h)
    {
        int pivot=arr[h];
        int i=l-1;
        for(int j=l; j<h; j++)
        {
            if(arr[j]<pivot)
            {
                i++;
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp=arr[i+1];
        arr[i+1]=arr[h];
        arr[h]=temp;
        return i+1;
    }
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        quick(arr, 0, arr.length-1);
        for(int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i] + " ");
        }

    }
}

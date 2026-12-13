package Algorithm;

public class t5_merge {
    public void merge(int[]arr, int l, int h)
    {
        if(l==h)return;
        int m=(l+h)/2;
        merge(arr, l, m);
        merge(arr, m+1, h);
        mergesort(arr, l, m, h);
    }
    public void mergesort(int[]arr, int l, int m, int h)
    {
        int n1=m-l+1;
        int n2=h-m;
        int[] l1=new int[n1];
        int[] l2=new int[n2];
        int k=l;
        for(int i=0; i<l1.length; i++)
        {
            l1[i]=arr[k];
            k++;
        }
        for(int i=0; i<l2.length; i++)
        {
            l2[i]=arr[k];
            k++;
        }
        int i=0, j=0;
        k=l;
        while(i<n1 && j<n2)
        {
            if(l1[i]<=l2[j])
            {
                arr[k]=l1[i];
                i++;
                k++;
            }
            else {
                arr[k]=l2[j];
                j++;
                k++;
            }
        }
        while(i<n1)
        {
            arr[k]=l1[i];
            i++;
            k++;
        }
        while(j<n2)
        {
            arr[k]=l2[j];
            j++;
            k++;
        }
    }
    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        merge obj=new merge();
        obj.mergersort(arr, 0, arr.length-1);
        for(int i=0; i< arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}

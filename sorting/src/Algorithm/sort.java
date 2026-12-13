package Algorithm;

public class sort{
static void mergersort(int[] arr, int low, int high)
{
    if(low==high)return;
    int mid=(low+high)/2;
    mergersort(arr, low, mid);
    mergersort(arr, mid+1, high);
    merge(arr, low, mid, high);
}
static void merge(int[] arr, int low, int mid, int high)
{
    int n1=mid-low+1;
    int n2=high-mid;
    int[] l1=new int[n1];
    int[] l2=new int[n2];
    int k=low;
    for(int i=0; i<n1; i++)
    {
        l1[i]=arr[k];
        k++;
    }
    for(int i=0; i<n2; i++)
    {
        l2[i]=arr[k];
        k++;
    }
    int i=0, j=0;
    k=low;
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
        int[] arr={5,4,3,2,1,0};
        mergersort(arr, 0, arr.length-1);
        for(int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i]+ " ");
        }
    }
}

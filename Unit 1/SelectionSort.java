public class SelectionSort 
{
    public static void main(String[] args)
    {
        int arr[] = {10, 64, 35, 33, 20};
        for(int i=0; i < arr.length-1; i++)
        {
            int min = i;
        for(int j = i + 1; j < arr.length; j++)
        {
            if(arr[j] < arr[min])
            {
                min =  j;
            }

        }
        int temp  = arr[i];
        arr[i] = arr[min];
        arr[min] = temp;

    }
    System.out.println("Sorted array:");

    for(int i =0; i < arr.length; i++)
    {
        System.out.println(arr[i]);
    }

    }
}

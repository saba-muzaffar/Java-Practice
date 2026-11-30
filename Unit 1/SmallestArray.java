public class SmallestArray 
{
    public static void main(String[] args)
    {
        int numbers[] = {10,20,80,90,30};
        int smallest = numbers[0];
        for(int i=1; i<5; i++)
        {
           if(numbers[i] < smallest)
           {
            smallest = numbers[i];
           }

        }
        System.out.println("Smallest number is:" +smallest);
    }
}


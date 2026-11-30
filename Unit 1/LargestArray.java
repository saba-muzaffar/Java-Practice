public class LargestArray 
{
    public static void main(String[] args)
    {
        int numbers[] = {10,20,80,90,30};
        int largest = numbers[0];
        for(int i=1; i<5; i++)
        {
           if(numbers[i] > largest)
           {
            largest = numbers[i];
           }

        }
        System.out.println("Largest number is:" +largest);
    }
}

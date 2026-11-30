public class LinearSearch 
{
   public static void main(String[] args)
   {
    int numbers[] = {10,20,30,40,50};

    int search = 60;
    boolean found = false;

    for(int i=0; i<5; i++)
    {
        if(numbers[i] == search)
            {
                System.out.println("Element found at index" +i);
                found = true;
                break;
            }
        if(!found)
            {
                System.out.println("Element not found");
            }    
    }
   } 
}

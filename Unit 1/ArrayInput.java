import java.util.Scanner;
public class ArrayInput 
{
    public static void main(String[] args) 
    {
      Scanner sc = new Scanner(System.in);
      int numbers[] = new int [5];
      System.out.println("Enter five numbers:"); 

      for(int i=1; i<=5; i++)
      {
        numbers[i] = sc.nextInt();
      }
      System.out.println("Array elements are:");
      for(int i=1; i<=5; i++)
      {
        System.out.println(numbers[i]);
      }
      sc.close();
    }
}

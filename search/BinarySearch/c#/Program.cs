public class Program
{
    public static void Main(String[] args)
    {
        Console.WriteLine("welcome to binary search !!");
        Console.Write(" Enter your key : ");
        int key = Convert.ToInt32(Console.ReadLine());
        int[] a = [6, 12, 14, 18, 22, 39, 55, 182];
        int low = 0;
        int high = a.Length - 1;
        BinarySearch(a, low, high, key);
    }
    
    public static void BinarySearch(int [] a, int low, int high, int key)
    {
        int mid = (low + high) / 2;
        if(low <= high)
        {
            if (a[mid] == key)
            {
                Console.WriteLine(" Element of index is " + mid);
            }
            else if (key < a[mid])
            {
                BinarySearch(a, low, mid - 1, key);
            }
            else if( key > a[mid])
            {
                BinarySearch(a, mid + 1, high, key);
            }
        }
        else
        {
            Console.WriteLine("Unsuccessful Binary search !!");
        }
    }
}
public class Program
{
    public static void Main(String[] args)
    {
        int[] a = [10, 14, 19, 26, 27, 31, 33, 35, 42, 44];
        int low = 0;
        int high = a.Length - 1;
        Console.WriteLine("welcome to Interpolation Search !!");
        Console.Write("Enter your key : ");
        int key = Convert.ToInt32(Console.ReadLine());
        int index = InterpolationSearch(a, low, high, key);
        Console.WriteLine("The element is found at index : " + index);
        Console.ReadKey();
    }
    public static int InterpolationSearch(int [] a, int low, int high, int key)
    {
        while (low <= high)
        {
            int mid = low + ((high - low) * (key - a[low]) / (a[high] - a[low]));
            if (a[mid] == key)
            {
                return mid;
            }
            else if (key < a[mid])
            {
                return InterpolationSearch(a, low, mid - 1, key);
            }
            else if (key > a[mid])
            {
                return InterpolationSearch(a, mid + 1, high, low);
            }
        }
        return -1;
    }
}

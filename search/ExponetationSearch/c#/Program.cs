public class Program
{
    public static void Main(String[] args)
    {
      int key;
      int [] arr = [6, 11, 19, 24, 33, 54, 67, 81, 94, 99];
	  Console.WriteLine("Array elements are: ");
	  for(int j = 0; j <arr.Length; j++){
	    Console.Write(arr[j] + " ");
	  }
        Console.WriteLine("");
        Console.WriteLine("=======================");
        Console.Write("\nEnter your key: ");
        key = Convert.ToInt32(Console.ReadLine());
        int index =  ExponetationSearch(arr, key);
        if (index >= 0)
        {
            Console.WriteLine("\nThe element to be searched: " + index);
        }
        else
        {
            Console.WriteLine("\nUnsuccessful Search");
        }
        Console.ReadKey();
    }
    static int ExponetationSearch(int [] arr, int key)
    {
        int n = arr.Length;
        int high = n - 1;
        int low = 0;
        int i = 0;
        int m = (int)Math.Floor(Math.Pow(2, i));

        if (arr[0] == key)
        {
            return 0;
        }
        // exponetation Search
        while (arr[m] <= key && m < n)
        {
            i++;
            m = (int)Math.Floor(Math.Pow(2, i));

            // binary search
            while (low <= high)
            {
                int mid = (int)(low + high) / 2;
                if (arr[mid] == key)
                {
                    return mid;
                }
                else if (arr[mid] < key)
                {
                    low = mid + 1;
                }
                else if (arr[mid] > key)
                {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
}
public class Program
{
    public static void Main(String[] args)
    {
        int key;
        int[] arr = [6, 11, 19, 24, 33, 54, 67, 81, 94, 99];
        Console.WriteLine("Array elements are: ");
        for (int j = 0; j < arr.Length; j++)
        {
            Console.Write(arr[j] + " ");
        }
        key = 67;
        Console.WriteLine("\nThe element to be searched: " + key);
        int pos = FibonnacySearch(arr, key);
        if (pos >= 0)
        {
            Console.WriteLine("\nThe element is found at index " + pos);
        }

        else
        {
            Console.WriteLine("\nUnsuccessful Search");
        }


    }
    static int FibonnacySearch(int[] a, int key)
    {
        int n = a.Length;
        int fibm2 = 0;
        int fibm1 = 1;
        int fibm = fibm1 + fibm2;
        int offset = -1;

        while (fibm < n)
        {
            fibm2 = fibm1;
            fibm1 = fibm;
            fibm = fibm1 + fibm2;
        }

        while (fibm > 1)
        {
            int i = Math.Min(offset + fibm2, n - 1);
            if (a[i] == key)
            {
                return i;
            }
            else if (a[i] < key)
            {
                fibm = fibm1;
                fibm1 = fibm2;
                fibm2 = fibm - fibm1;
                offset = i;
            }
            else if (a[i] > key)
            {
                fibm = fibm2;
                fibm1 = fibm1 - fibm2;
                fibm2 = fibm - fibm1;
            }
        }
        return -1;
    }
}
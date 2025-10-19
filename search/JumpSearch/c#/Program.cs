public class Program
{
    public static void Main(String[] args){
        Console.WriteLine("welcome to JumpSearch !!!");
        int[] a = [12, 44, 32, 18, 4, 10, 66, 1, 9, 72];
        Array.Sort(a);
        Console.Write("Enter your key : ");
        int key = Convert.ToInt32(Console.ReadLine());
        int index = JumpSearch(a, key);
        if(index >= 0)
        {
            Console.WriteLine("The position of element in the array is " + index);
        }
        else
        {
            Console.WriteLine("Not found position of element in the array !!");
        }
        Console.ReadKey();
    }
    public static int JumpSearch(int [] a, int key)
    {
        int k, n, m, i;
        i = 0;
        n = a.Length;
        m = Convert.ToInt32(Math.Sqrt(n));
        k = m;

        while (m < n && a[m] <= key)
        {
            i = m;
            m += k;
            if (m > n - 1)
            {
                m = m - k;
                break;
            }
        }
        for (int j = i; j <= m; j++)
        {
            if (a[j] == key)
            {
                return j;
            }
        }
        return -1;
    }
}
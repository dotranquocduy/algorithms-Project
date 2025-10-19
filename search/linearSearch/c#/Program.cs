using System;
class Program
{
    static void Main(String[] args)
    {
        Console.WriteLine("helllo world");
        Console.WriteLine("Linear Search ...");
        int key, n;
        n = 6;
        int[] a = [12, 44, 32, 18, 4, 10, 66];
        Console.Write("Enter your key: ");
        key = Convert.ToInt32(Console.ReadLine());
        LinearSearch(a, n, key);

    }

    public static void LinearSearch(int[] a, int n, int key)
    {
        Boolean flag = false;
        for (int i = 0; i <= n; i++)
        {
            if (a[i] == key)
            {
                flag = true;
                Console.WriteLine("the position of the element {0} in the array is {1} ", a[i], i);
                break;
            }

        }
        if (!flag)
        {
            Console.WriteLine("Not found the position of the element in the array");
        }
    }
}
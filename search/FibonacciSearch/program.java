package search.FibonacciSearch;

public class program {

    public static void main(String[] args) {
        int key;
        int arr[] = { 6, 11, 19, 24, 33, 54, 67, 81, 94, 99 };
        System.out.print("Array elements are: ");
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + " ");
        } 
        key = 67;
        System.out.print("\nThe element to be searched: " + key);
        int pos = FibonacciSearch(arr, key);
        if (pos >= 0)
            System.out.print("\nThe element is found at index " + pos);
        else
            System.out.print("\nUnsuccessful Search");
    
    }

    static int FibonacciSearch(int[] a, int key) {
        int Fibm1 = 1;
        int Fibm2 = 0;
        int offset = -1;
        int Fibm = Fibm1 + Fibm2;
        int n = a.length;
        while (Fibm < n) {
            Fibm2 = Fibm1;
            Fibm1 = Fibm;
            Fibm = Fibm1 + Fibm2;

        }

        while (Fibm > 1) {
            int i = Math.min(offset + Fibm2, n - 1);
            if (a[i] == key) {
                return i;
            } else if (a[i] < key) { // nho hon key => lay fibbonacy 1
                Fibm = Fibm1;
                Fibm1 = Fibm2;
                Fibm2 = Fibm - Fibm1;
                offset = i;
            } else if (a[i] > key) { // lon hon key => lay fibbonacy 2
                Fibm = Fibm2;
                Fibm1 = Fibm1 - Fibm2;
                Fibm2 = Fibm - Fibm1;
            }
        }
        return -1;
    }
}

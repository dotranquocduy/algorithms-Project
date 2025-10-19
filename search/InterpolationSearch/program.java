package search.InterpolationSearch;

import java.util.Scanner;

public class program {
    
    public static void main(String[] args){
        int [] a = { 10, 14, 19, 26, 27, 31, 33, 35, 42, 44 };
        int low = 0;
        int high = a.length -1;
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your key: ");
            int key = scanner.nextInt();
            int index = InterpolationSearch(a, low, high, key);
            if (index != -1){
                System.out.printf("The element is found at index %d\n", index);
            }else{
                System.out.printf("Not found index in the array !");
            }
        }
    }
    
    public static int InterpolationSearch(int []a, int low, int high, int key){
        while(low <= high && key >= a[low] && key <= a[high]){
            int mid = low +(((high -low)*(key - a[low]))/(a[high] - a[low]));
            if( a[mid] == key){
               return mid;
            }
            else if(key < a[mid]){
               return InterpolationSearch(a, low, mid -1, key);
            }
            else if(key > a[mid]){
               return InterpolationSearch(a, mid + 1, high, key);
            }
        }
        return -1;
    } 
}

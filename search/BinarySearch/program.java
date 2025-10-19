package search.BinarySearch;

import java.util.Scanner;

public class program {
    public static void main(String[] args){
        System.out.println("welcome algorithm Binary search");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your key: ");
            int key = scanner.nextInt();
            int [] a = {12, 14, 18, 22, 39};
            int low = 0;
            int high = a.length -1;
            BinarySearch(a, low, high, key);
        }
        
    }
    public static void BinarySearch(int [] a, int low, int high, int key ) {
        int mid = (low +high) /2;
        if(low <= high){
            if(a[mid] == key){
                System.out.println("Element found at index "+ mid);
            }
            else if(key < a[mid]){
                BinarySearch(a, low, mid -1, key);
            }
            else if(key > a[mid]){
                BinarySearch(a, mid + 1, high, key);
            }
        }else{
            System.out.println("Unsuccessful Binary Search");
        }
    }
}

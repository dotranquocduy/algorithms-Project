package search.ExponetationSearch;

import java.util.Scanner;

public class program {
 
    public static void main(String[] args){
    int key;
      int arr[] = {6, 11, 19, 24, 33, 54, 67, 81, 94, 99};
	  System.out.print("Array elements are: ");
	  for(int j = 0; j<arr.length; j++){
	     System.out.print(arr[j] + " ");
	  }
     
      try (Scanner scanner = new Scanner(System.in)) {
         System.out.print("\nEnter your key: ");
        key = scanner.nextInt();
        int index =  ExponetationSearch(arr, key);
        if (index >=0){
            System.out.print("\nThe element to be searched: " + index);
        }else{
             System.out.print("\nUnsuccessful Search");
        }
        
    }
      
    }
    public static int ExponetationSearch(int [] a, int key){
        int n = a.length;
        int low = 0;
        int high = n -1;
        int i =0;
        int m = (int)Math.pow(2, i);    // bien phu cua mid de tim kiem theo cap so nhan
        
        // vi tri dau
        if(a[0] == key ){
            return 0;
        }
        
        
        while(a[m] <= key && m < n){
            //tim kiem theo cap so nhan
            i++;
            m = (int)Math.pow(2, i);
            //sau do tim kiem theo dang binary search chia de tri

            while (low <= high) {
                int mid =  (int)(low + high)/2;  // bien chinh mid tim key
                
                if(a[mid] == key){
                    return mid;
                }
                else if (a[mid] < key) {
                    low = mid + 1;
                }
                else if(a[mid] > key){
                    high = mid -1;
                }
            
            }
        }

        return -1;
    
    }
}

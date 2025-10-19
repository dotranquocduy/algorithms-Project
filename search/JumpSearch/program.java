package search.JumpSearch;

import java.util.Arrays;
import java.util.Scanner;

public class program {
    public static void main(String[] args){
        System.err.println("Welcome to Jumping Search !!");
        int [] a = {12, 44, 32, 18, 4, 10, 66 ,1 ,9, 72};
        Arrays.sort(a); // bat buoc sort phan tu tu thap len cao moi dung jumping search
        try (Scanner scanner = new Scanner(System.in)) {
            System.err.print("Enter your key : ");
            int key = scanner.nextInt();
            int index = JumpSearch(a, key);
            if(index != -1){
                System.out.println("The position of element in the array is " + index);
            }else{
                System.out.println("Not found position of element in the array !!");
            }
        }
        
    }
    public static int JumpSearch(int [] a, int key){
        int i, k, m;
        int n = a.length;
        i =0;
        m = (int)Math.sqrt(n);
        k = m;

        while(a[m] <= key && m <= n-1){
            i = m;
            m +=k;

            if (m > n-1){ 
                m = m-k;
                break;
            }
        }

        for(int j = i; j<= m; j++ ){
            if(key == a[j]){
                return j;
            }
        }
        return -1;
    }
}

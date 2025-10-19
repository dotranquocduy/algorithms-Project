import java.util.Scanner;

public class program{
    public static void main(String[] args) {
        System.out.println("hello");
        int n, key;
        System.out.println("enter your key: ");
        try (Scanner scanner = new Scanner(System.in)) {
            key = scanner.nextInt();
        }
        n = 6;
        int a[] = {12, 44, 32, 18, 4, 10, 66};
         linear_search(a, n, key);
    }

    public static void linear_search(int [] a, int n, int key){
        boolean flag = false;
        for(int i =0; i<= n ; i++){
            if(key == a[i]){
                flag = true;
                System.out.printf("The position of element %d in the array is: %d", a[i], i );
                break;
            }

        }
        if(!flag){
            System.out.println("The position of element in the array is not founded ");
        }
    }


}
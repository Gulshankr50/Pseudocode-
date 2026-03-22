import java.util.*;
public class ArrayExample {
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];

        // Read array elements
        for(int i = 0; i <= 4; i++) {
            System.out.print("Enter element: ");
            a[i] = sc.nextInt();
        }

        // Print array elements
        for(int i = 0; i <= 4; i++) {
            System.out.println(a[i]);
        }
    }
}

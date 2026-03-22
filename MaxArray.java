import java.util.*;;
public class MaxArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a[] = new int[5];
        int max;

        // Read elements
        for(int i = 0; i < 5; i++) {
            System.out.print("Enter number: ");
            a[i] = sc.nextInt();
        }

        max = a[0];

        // Find maximum
        for(int i = 0; i < 5; i++) {
            if(a[i] > max) {
                max = a[i];
            }
        }

        System.out.println("Maximum number = " + max);
    }
}

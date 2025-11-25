package corp.skull.Algorithms.Searching;
import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        int[] a = new int[100];
        int n, i, key;
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter n : ");
        n = ip.nextInt();
        System.out.println("Enter array : ");
        for (i = 0; i < n; i++) a[i] = ip.nextInt();
        System.out.println("Enter element to search : ");
        key = ip.nextInt();
        int pos = -1;
        for (i = 0; i < n; i++) {
            if (a[i] == key) {
                pos = i;
                break;
            }
        }
        if (pos == -1)
            System.out.println("Element not found");
        else
            System.out.println("Element found at index : " + pos);
    }
}

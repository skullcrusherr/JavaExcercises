package corp.skull.Algorithms.Sorting;
import java.util.Scanner;
public class QuickSort {
    public static void main(String[] args) {
        int[] a = new int[100];
        int n, i;
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter n : ");
        n = ip.nextInt();
        System.out.println("Enter array : ");
        for (i = 0; i < n; i++) a[i] = ip.nextInt();
        System.out.println("Before sorting : ");
        for (i = 0; i < n; i++) System.out.print(a[i] + " ");
        System.out.println();
        int[] stack = new int[n];
        int top = -1;
        stack[++top] = 0;
        stack[++top] = n - 1;
        while (top >= 0) {
            int high = stack[top--];
            int low = stack[top--];
            int pivot = a[high];
            int p = low - 1;
            for (int j = low; j < high; j++) {
                if (a[j] <= pivot) {
                    p++;
                    int temp = a[p];
                    a[p] = a[j];
                    a[j] = temp;
                }
            }
            int pivotIndex = p + 1;
            int temp = a[pivotIndex];
            a[pivotIndex] = a[high];
            a[high] = temp;
            if (pivotIndex - 1 > low) {
                stack[++top] = low;
                stack[++top] = pivotIndex - 1;
            }
            if (pivotIndex + 1 < high) {
                stack[++top] = pivotIndex + 1;
                stack[++top] = high;
            }
        }
        System.out.println("After sorting : ");
        for (i = 0; i < n; i++) System.out.print(a[i] + " ");
        System.out.println();
    }
}

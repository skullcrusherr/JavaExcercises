package corp.skull.Algorithms.Sorting;

import java.util.Scanner;

public class MergeSort {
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
        int[] temp = new int[n];
        for (int size = 1; size < n; size = size * 2) {
            int leftStart;
            for (leftStart = 0; leftStart + size < n; leftStart += 2 * size) {
                int mid = leftStart + size - 1;
                int rightEnd = Math.min(leftStart + 2 * size - 1, n - 1);
                int p = leftStart;
                int q = mid + 1;
                int k = leftStart;
                while (p <= mid && q <= rightEnd) {
                    if (a[p] <= a[q]) temp[k++] = a[p++];
                    else temp[k++] = a[q++];
                }
                while (p <= mid) temp[k++] = a[p++];
                while (q <= rightEnd) temp[k++] = a[q++];
            }
            for (int j = leftStart; j < n; j++) {
                temp[j] = a[j];
            }
            for (i = 0; i < n; i++) {
                a[i] = temp[i];
            }
        }
        System.out.println("After sorting : ");
        for (i = 0; i < n; i++) System.out.print(a[i] + " ");
        System.out.println();
    }
}

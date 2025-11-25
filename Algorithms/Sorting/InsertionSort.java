package corp.skull.Algorithms.Sorting;

import java.util.Scanner;

public class InsertionSort {
    public static void main(String[] args) {
        int[] a=new int[100];
        int n,i;
        Scanner ip=new Scanner(System.in);
        System.out.println("Enter n : ");
        n=ip.nextInt();
        System.out.println("Enter array : ");
        for(i=0;i<n;i++) a[i]=ip.nextInt();
        System.out.println("Before sorting : ");
        for(i=0;i<n;i++) System.out.print(a[i]+" ");
        System.out.println();
        for(i=1;i<n;i++)
        {
            int key=a[i];
            int j=i-1;
            while (j>=0 && a[j]>key) {
                a[j+1]=a[j];
                j=j-1;
            }
            a[j+1]=key;
        }
        System.out.println("After sorting : ");
        for(i=0;i<n;i++) System.out.print(a[i]+" ");
        System.out.println();
    }
}

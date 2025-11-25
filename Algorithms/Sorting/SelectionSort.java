package corp.skull.Algorithms.Sorting;

import java.util.Scanner;

public class SelectionSort {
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
        for(i=0;i<n-1;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(a[j]<a[min])
                {
                    min=j;
                }
            }
            int temp=a[i];
            a[i]=a[min];
            a[min]=temp;
        }
        System.out.println("After sorting : ");
        for(i=0;i<n;i++) System.out.print(a[i]+" ");
        System.out.println();
    }
}

package corp.skull.Algorithms.Sorting;

import java.util.Scanner;

public class BubbleSort {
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
        for(i=0;i<n;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println("After sorting : ");
        for(i=0;i<n;i++) System.out.print(a[i]+" ");
        System.out.println();
    }
}

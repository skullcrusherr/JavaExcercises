package corp.skull.Algorithms.Searching;
import java.util.Scanner;
public class BinarySearch {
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
        for(i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(a[j]>a[i])
                {
                    int temp=a[j];
                    a[j]=a[i];
                    a[i]=temp;
                }
            }
        }
        int low = 0;
        int high = n - 1;
        int pos = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (a[mid] == key) {
                pos = mid;
                break;
            } else if (a[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (pos == -1)
            System.out.println("Element not found");
        else
            System.out.println("Element found at index : " + pos);
    }
}

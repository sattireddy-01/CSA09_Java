package Training;
import java.util.*;

public class Timecomplexity {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        int n = 5;
        int[] a = new int[n];
        int s = 4;
        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        boolean found = false;

        // Search for the element and print index if found
        for(int i = 0; i < n; i++) {
            if(a[i] == s) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;  // stop after first match
            }
        }

        if(!found) {
            System.out.println("-1"); // print -1 only once if not found
        }
        
        sc.close(); // always close the scanner
    }
}

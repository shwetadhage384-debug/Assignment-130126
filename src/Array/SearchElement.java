package Array;

import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        // Input size of array
        int n = read.nextInt();
        int[] arr = new int[n];

        // Input array elements
        for (int i = 0; i < n; i++) {
            arr[i] = read.nextInt();
        }

        // Input element to search
        int x = read.nextInt();

        boolean found = false;

        // Linear search
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                found = true;
                break;
            }
        }

        // Output result
        if (found) {
            System.out.println("Found");
        } 
        else {
            System.out.println("Not Found");
        }

        read.close();
    }
}

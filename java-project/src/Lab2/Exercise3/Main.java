package Lab2.Exercise3;

import java.util.Arrays;
import java.util.Random;

public class Main {
    
    public static void main(String[] args) {
        int[] arr = new int[1000];
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(10000);
        }
        
        System.out.println("Array size: " + arr.length);
        System.out.println("=" .repeat(60));

        System.out.println("\n1. FINDING MINIMUM ELEMENT");
        System.out.println("-" .repeat(60));
        long startTime = System.nanoTime();
        int min = Algo.findMin(arr);
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        
        System.out.println("Minimum element: " + min);
        System.out.println("Time taken: " + duration);

        System.out.println("\n2. FINDING MAXIMUM ELEMENT");
        System.out.println("-" .repeat(60));
        startTime = System.nanoTime();
        int max = Algo.findMax(arr);
        endTime = System.nanoTime();
        duration = endTime - startTime;
        
        System.out.println("Maximum element: " + max);
        System.out.println("Time taken: " + duration);

        System.out.println("\n3. BINARY SEARCH");
        System.out.println("-" .repeat(60));
        

        int[] sortedArr = arr.clone();
        Arrays.sort(sortedArr);
        
        // Test Case 1: Search for the first element
        int targetFirst = sortedArr[0];
        System.out.println("\nTest Case 1: Searching for first element (" + targetFirst + ")");
        startTime = System.nanoTime();
        int indexFirst = Algo.binarySearch(sortedArr, targetFirst);
        endTime = System.nanoTime();
        duration = endTime - startTime;
        
        System.out.println("Found at index: " + indexFirst);
        System.out.println("Time taken " + duration);
        
        // Test Case 2: Search for the middle element
        int targetMiddle = sortedArr[sortedArr.length / 2];
        System.out.println("\nTest Case 2: Searching for middle element (" + targetMiddle + ")");
        startTime = System.nanoTime();
        int indexMiddle = Algo.binarySearch(sortedArr, targetMiddle);
        endTime = System.nanoTime();
        duration = endTime - startTime;
        
        System.out.println("Found at index: " + indexMiddle);
        System.out.println("Time taken " + duration);
        
        // Test Case 3: Search for the last element
        int targetLast = sortedArr[sortedArr.length - 1];
        System.out.println("\nTest Case 3: Searching for last element (" + targetLast + ")");
        startTime = System.nanoTime();
        int indexLast = Algo.binarySearch(sortedArr, targetLast);
        endTime = System.nanoTime();
        duration = endTime - startTime;
        
        System.out.println("Found at index: " + indexLast);
        System.out.println("Time taken: " + duration);
        
        // Test Case 4: Search for a non-existing element
        int targetNotFound = 99999;
        System.out.println("\nTest Case 4: Searching for non-existing element (" + targetNotFound + ")");
        startTime = System.nanoTime();
        int indexNotFound = Algo.binarySearch(sortedArr, targetNotFound);
        endTime = System.nanoTime();
        duration = endTime - startTime;
        
        System.out.println("Found at index: " + indexNotFound + " (not found)");
        System.out.println("Time taken " + duration);
    }
}

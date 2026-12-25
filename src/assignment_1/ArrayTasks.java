package assignment_1;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Array lab exercises (Questions 1 to 4).
 */
public class ArrayTasks {

    // Helper container so Question 2 cleanly returns the new array alongside metadata
    public static final class RandomRemovalResult {
        public final int[] updatedArray;
        public final int removedIndex;
        public final int removedValue;

        public RandomRemovalResult(int[] updatedArray, int removedIndex, int removedValue) {
            this.updatedArray = updatedArray;
            this.removedIndex = removedIndex;
            this.removedValue = removedValue;
        }
    }

    // Question 1: Write a program to clone an array
    // Manual element-by-element copy to demonstrate the underlying logic
    // (Java also provides source.clone() or Arrays.copyOf()).
    public static int[] cloneArray(int[] source) {
        if (source == null) {
            return null;
        }
        int[] copy = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            copy[i] = source[i];
        }
        return copy;
    }

    // Question 2: Write a program in Java to remove a random element from an array
    public static RandomRemovalResult removeRandomElement(int[] source) {
        if (source == null || source.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty.");
        }

        int removeIndex = ThreadLocalRandom.current().nextInt(source.length);
        int removedValue = source[removeIndex];
        int[] result = new int[source.length - 1];

        for (int i = 0, dest = 0; i < source.length; i++) {
            if (i == removeIndex) {
                continue;
            }
            result[dest++] = source[i];
        }
        return new RandomRemovalResult(result, removeIndex, removedValue);
    }

    // Question 3: Write a program in Java to remove a specific element from an array
    // Removes all occurrences of target; if target is not found, returns an independent clone.
    public static int[] removeSpecificElement(int[] source, int target) {
        if (source == null) {
            return null;
        }

        int matches = 0;
        for (int value : source) {
            if (value == target) {
                matches++;
            }
        }

        if (matches == 0) {
            return cloneArray(source);
        }

        int[] result = new int[source.length - matches];
        for (int i = 0, dest = 0; i < source.length; i++) {
            if (source[i] != target) {
                result[dest++] = source[i];
            }
        }
        return result;
    }

    // Question 4: Write a Java program to reverse an array
    // Two-pointer in-place reversal: O(n) time, O(1) extra space.
    public static void reverseArray(int[] array) {
        if (array == null || array.length <= 1) {
            return;
        }

        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] original = {12, 25, 37, 25, 48, 59};
        System.out.println("Original Array: " + Arrays.toString(original));

        // Test Q1
        int[] cloned = cloneArray(original);
        cloned[0] = 999; // Modify clone to verify independence
        System.out.println("\n[Q1] Cloned Array (after changing index 0 to 999): " + Arrays.toString(cloned));
        System.out.println("[Q1] Original Remains Unchanged: " + Arrays.toString(original));

        // Test Q2
        RandomRemovalResult randomResult = removeRandomElement(original);
        System.out.println("\n[Q2] Removed index " + randomResult.removedIndex
                + " (value " + randomResult.removedValue + "): "
                + Arrays.toString(randomResult.updatedArray));

        // Test Q3
        int target = 25;
        int[] withoutTarget = removeSpecificElement(original, target);
        System.out.println("\n[Q3] After removing all occurrences of " + target + ": "
                + Arrays.toString(withoutTarget));

        // Test Q4
        int[] toReverse = cloneArray(original);
        reverseArray(toReverse);
        System.out.println("\n[Q4] Reversed Array: " + Arrays.toString(toReverse));
    }
}
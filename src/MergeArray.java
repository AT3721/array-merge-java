package src;

import java.util.Arrays;
import java.util.Random;

public class MergeArray {
    public static void main(String[] args) {
        int[] arr1 = new int[5];
        int[] arr2 = new int[6];
        int[] arr3 = new int[11];

        Random random = new Random();

        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = random.nextInt(10);
        }

        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = random.nextInt(10);
        }

        System.out.println("First array: " + Arrays.toString(arr1));
        System.out.println("Second array: " + Arrays.toString(arr2));

        for (int i = 0; i < arr1.length; i++) {
            arr3[i] = arr1[i];
        }

        System.out.println("Merged array: " + Arrays.toString(arr3));

        int cnt = 0;

        for (int i = arr1.length; i < arr3.length; i++) {
            arr3[i] = arr2[cnt];
            cnt++;
        }


        System.out.println("Merged array: " + Arrays.toString(arr3));

    }
}

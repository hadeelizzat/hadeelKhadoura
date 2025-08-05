package hadeelkhadoura;

import java.util.Arrays;
import java.util.Random;

public class HadeelKhadoura {

    public static void insertionSort(int[] list) {
        for (int i = 1; i < list.length; i++) {
            int currentElement = list[i];
            int j = i - 1;

            while (j >= 0 && list[j] > currentElement) {
                list[j + 1] = list[j];
                j--;
            }

            list[j + 1] = currentElement;
        }
    }

    public static void selectionSort(int[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            int currentMin = list[i];
            int currentMinIndex = i;

            for (int j = i + 1; j < list.length; j++) {
                if (currentMin > list[j]) {
                    currentMin = list[j];
                    currentMinIndex = j;
                }
            }
            if (currentMinIndex != i) {
                list[currentMinIndex] = list[i];
                list[i] = currentMin;
            }
        }
    }

    public static void bubbleSort(int[] list) {
        boolean needNextPass = true;

        for (int k = 1; k < list.length && needNextPass; k++) {
            // Array may be sorted and next pass not needed
            needNextPass = false;
            for (int i = 0; i < list.length - k; i++) {
                if (list[i] > list[i + 1]) {
                    // Swap list[i] with list[i + 1]
                    int temp = list[i];
                    list[i] = list[i + 1];
                    list[i + 1] = temp;
                    needNextPass = true; // Next pass still needed
                }
            }
        }
    }

    public static void mergeSort(int[] list) {
        if (list.length > 1) {
            // Split the list into two halves
            int[] firstHalf = new int[list.length / 2];
            System.arraycopy(list, 0, firstHalf, 0, list.length / 2);
            mergeSort(firstHalf);

            int secondHalfLength = list.length - list.length / 2;
            int[] secondHalf = new int[secondHalfLength];
            System.arraycopy(list, list.length / 2,
                    secondHalf, 0, secondHalfLength);
            mergeSort(secondHalf);

            // Merge firstHalf with secondHalf into list
            merge(firstHalf, secondHalf, list);
        }
    }

    public static void merge(int[] list1, int[] list2, int[] temp) {
        int current1 = 0; // Current index in list1
        int current2 = 0; // Current index in list2
        int current3 = 0; // Current index in temp

        while (current1 < list1.length && current2 < list2.length) {
            if (list1[current1] < list2[current2]) {
                temp[current3++] = list1[current1++];
            } else {
                temp[current3++] = list2[current2++];
            }
        }

        while (current1 < list1.length) {
            temp[current3++] = list1[current1++];
        }

        while (current2 < list2.length) {
            temp[current3++] = list2[current2++];
        }
    }

    public static void quickSort(int[] list) {
        quickSort(list, 0, list.length - 1);
    }

    public static void quickSort(int[] list, int first, int last) {
        if (last > first) {
            int pivotIndex = partition(list, first, last);
            quickSort(list, first, pivotIndex - 1);
            quickSort(list, pivotIndex + 1, last);
        }
    }

    public static int partition(int[] list, int first, int last) {
        int pivot = list[first]; // Choose the first element as pivot
        int low = first + 1;
        int high = last;

        while (high > low) {
            // Search forward from left
            while (low <= high && list[low] <= pivot) {
                low++;
            }

            // Search backward from right
            while (low <= high && list[high] > pivot) {
                high--;
            }

            // Swap two elements in the list
            if (high > low) {
                int temp = list[high];
                list[high] = list[low];
                list[low] = temp;
            }
        }

        while (high > first && list[high] >= pivot) {
            high--;
        }

        // Swap pivot with list[high]
        if (pivot > list[high]) {
            list[first] = list[high];
            list[high] = pivot;
            return high;
        } else {
            return first;
        }
    }

    public static void main(String[] args) {
// تجريب على قيم صغيرة
        int[] array = new int[]{10, 8, 7, -2, 20, -4, 0, 44, 100, 77};
        int[] arrayCopy1 = Arrays.copyOf(array, array.length);
        int[] arrayCopy2 = Arrays.copyOf(array, array.length);
        int[] arrayCopy3 = Arrays.copyOf(array, array.length);
        int[] arrayCopy4 = Arrays.copyOf(array, array.length);
        int[] arrayCopy5 = Arrays.copyOf(array, array.length);
        insertionSort(arrayCopy1);
        for (int i = 0; i < arrayCopy1.length; i++) {
            System.out.print(arrayCopy1[i] + " ");
        }
        System.out.println();
        selectionSort(arrayCopy2);
        for (int i = 0; i < arrayCopy2.length; i++) {
            System.out.print(arrayCopy2[i] + " ");
        }
        System.out.println();
        bubbleSort(arrayCopy3);
        for (int i = 0; i < arrayCopy3.length; i++) {
            System.out.print(arrayCopy3[i] + " ");
        }
        System.out.println();
        mergeSort(arrayCopy4);
        for (int i = 0; i < arrayCopy4.length; i++) {
            System.out.print(arrayCopy4[i] + " ");
        }
        System.out.println();
        quickSort(arrayCopy5);
        for (int i = 0; i < arrayCopy5.length; i++) {
            System.out.print(arrayCopy5[i] + " ");
        }
        System.out.println();
        /////////////////////////////////////////////////////////////////////
        System.out.printf("%-16s", "Input Size");
        System.out.printf("%-14s", "Insertion");
        System.out.printf("%-14s", "Selection");
        System.out.printf("%-14s", "Bubble");
        System.out.printf("%-14s", "Merge");
        System.out.printf("%-14s", "Quick");
        System.out.println();

        Random random = new Random();
        int[] array10000 = new int[10000];
        for (int i = 0; i < array10000.length; i++) {
            array10000[i] = random.nextInt(100000);
        }
        sortingtypes(array10000);

        //  System.out.printf("%-16s", "10,000");
        int[] array100000 = new int[100000];
        for (int i = 0; i < array100000.length; i++) {
            array100000[i] = random.nextInt(100000);
        }
        sortingtypes(array100000);

        int[] array1000000 = new int[1000000];
        for (int i = 0; i < array1000000.length; i++) {
            array1000000[i] = random.nextInt(100000);
        }
        sortingtypes(array1000000);
        int[] array10000000 = new int[1000000];
        for (int i = 0; i < array10000000.length; i++) {
            array10000000[i] = random.nextInt(10000000);
        }
        sortingtypes(array10000000);

        int[] array100000000 = new int[1000000];
        for (int i = 0; i < array100000000.length; i++) {
            array100000000[i] = random.nextInt(100000000);
        }
        sortingtypes(array100000000);

    }

    public static void sortingtypes(int[] list) {
        int[] arrayCopy1 = Arrays.copyOf(list, list.length);
        int[] arrayCopy2 = Arrays.copyOf(list, list.length);
        int[] arrayCopy3 = Arrays.copyOf(list, list.length);
        int[] arrayCopy4 = Arrays.copyOf(list, list.length);
        int[] arrayCopy5 = Arrays.copyOf(list, list.length);
        System.out.printf("%-16s", (long) list.length);
        long start = System.currentTimeMillis();
        insertionSort(arrayCopy1);
        System.out.printf("%-14s", System.currentTimeMillis() - start + "(ms)");
        start = System.currentTimeMillis();
        selectionSort(arrayCopy2);
        System.out.printf("%-14s", System.currentTimeMillis() - start + "(ms)");
        start = System.currentTimeMillis();
        bubbleSort(arrayCopy3);
        System.out.printf("%-14s", System.currentTimeMillis() - start + "(ms)");
        start = System.currentTimeMillis();
        mergeSort(arrayCopy4);
        System.out.printf("%-14s", System.currentTimeMillis() - start + "(ms)");
        start = System.currentTimeMillis();
        quickSort(arrayCopy5);
        System.out.printf("%-14s", System.currentTimeMillis() - start + "(ms)");
        System.out.println();

    }
}

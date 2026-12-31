/**
 * Test version of A2 WordCountSort (uses a string dataset instead of file input)
 * Author: Yousif Elia (based on Jianguo Lu starter)
 */

import java.util.*;

public class WordCountSort_Test {

    // --- Sorting Algorithms --------------------------------------------------
    public static void selectionSort(String[] data) {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (data[minIndex].compareTo(data[j]) > 0) {
                    minIndex = j;
                }
            }
            if (i != minIndex)
                swap(data, minIndex, i);
        }
    }

    public static void insertionSort(String[] data) {
        int n = data.length;
        for (int k = 1; k < n; k++) {
            String cur = data[k];
            int j = k;
            while (j > 0 && data[j - 1].compareTo(cur) > 0) {
                data[j] = data[j - 1];
                j--;
            }
            data[j] = cur;
        }
    }

    public static void merge(String[] S1, String[] S2, String[] S) {
        int i = 0, j = 0;
        while (i + j < S.length) {
            if (j == S2.length || (i < S1.length && S1[i].compareTo(S2[j]) < 0))
                S[i + j] = S1[i++];
            else
                S[i + j] = S2[j++];
        }
    }

    public static void mergeSort(String[] S) {
        int n = S.length;
        if (n < 2)
            return;
        int mid = n / 2;
        String[] S1 = Arrays.copyOfRange(S, 0, mid);
        String[] S2 = Arrays.copyOfRange(S, mid, n);
        mergeSort(S1);
        mergeSort(S2);
        merge(S1, S2, S);
    }

    private static void swap(String[] array, int i, int j) {
        String tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    // --- Count array sort ----------------------------------------------------
    public static Integer count_ARRAY_SORT(String[] tokens, String sortMethod) {

        if (sortMethod.equals("SELECT"))
            selectionSort(tokens);
        else if (sortMethod.equals("INSERT"))
            insertionSort(tokens);
        else if (sortMethod.equals("MERGE"))
            mergeSort(tokens);
        else
            System.out.println(sortMethod + " sorting method does not exist.");

        int CAPACITY = tokens.length;
        String[] words = new String[CAPACITY];
        int[] counts = new int[CAPACITY];
        int j = 0, k = 0;
        int len = tokens.length;
        while (j < len - 1) {
            int duplicates = 1;
            while (j < len - 2 && tokens[j].equals(tokens[j + 1])) {
                j++;
                duplicates++;
            }

            words[k] = tokens[j];
            counts[k] = duplicates;
            j++;
            k++;
        }

        Integer[] copyOfCounts = new Integer[k];
        for (int i = 0; i < k; i++)
            copyOfCounts[i] = counts[i];
        Arrays.sort(copyOfCounts);

        // If dataset < 200 unique words, just return smallest count
        int idx = Math.max(0, k - 200);
        return copyOfCounts[idx];
    }

    // --- readTextGOOD Simulation (from string) -------------------------------
    static String[] readTextGOOD(String text) {
        StringBuilder sb = new StringBuilder();
        sb.append(text);
        String all = sb.toString().trim();
        if (all.isEmpty()) return new String[0];
        String[] tokens = all.split("[^a-zA-Z]+");
        for (int i = 0; i < tokens.length; i++)
            tokens[i] = tokens[i].toLowerCase();
        return tokens;
    }

    // --- Main test -----------------------------------------------------------
    public static void main(String[] args) {
        // Example small text dataset
        String dataset = "Java is fast. Java is powerful. Sorting algorithms like Merge Sort and Insertion Sort are fun to learn!";

        String[] METHODS = { "MERGE", "INSERT", "SELECT" };

        for (String method : METHODS) {
            String[] tokens = readTextGOOD(dataset);
            long start = System.currentTimeMillis();
            Integer freq = count_ARRAY_SORT(tokens, method);
            long end = System.currentTimeMillis();

            System.out.printf("%s sort -> 200th freq: %d | Time: %d ms%n",
                    method, freq, (end - start));
        }
    }
}

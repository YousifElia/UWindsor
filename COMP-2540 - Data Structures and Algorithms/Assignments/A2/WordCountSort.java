/**
 * A2 Test Version of WordCountSort using readTextGOOD (no files needed)
 * Author: Yousif Elia (based on Jianguo Lu starter)
 */

import java.util.*;

public class WordCountSort {

    // -------------------- Sorting Methods --------------------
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

    // -------------------- Word Counting --------------------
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

        int idx = Math.max(0, k - 200);
        return copyOfCounts[idx];
    }

    // -------------------- readTextGOOD --------------------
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

    // -------------------- MAIN --------------------
    public static void main(String[] args) {

        String baseText = """
            Java is fast Java is powerful Sorting algorithms like Merge Sort and Insertion Sort are fun to learn
            Data structures make programming better Merge sort divide conquer merge conquer merge conquer
            Computer science teaches us logic loops and recursion recursion recursion recursion fun fun fun
            """;

        // Simulate increasing dataset sizes by repeating the text
        String[] DATASETS = {"Small", "Medium", "Large", "XL", "XXL"};
        String[] METHODS = {"MERGE", "INSERT", "SELECT"};

        for (int j = 0; j < DATASETS.length; j++) {
            System.out.println("Data is " + DATASETS[j]);

            // make dataset bigger each time
            String text = baseText.repeat((int) Math.pow(2, j));
            for (String method : METHODS) {
                String[] tokens = readTextGOOD(text);
                long startTime = System.currentTimeMillis();
                Integer freq = count_ARRAY_SORT(tokens, method);
                long endTime = System.currentTimeMillis();
                String time = String.format("%12d", endTime - startTime);
                System.out.println(method + " method\t time=" + time + ".\t 200th freq is " + freq);
            }
            System.out.println();
        }
    }
}

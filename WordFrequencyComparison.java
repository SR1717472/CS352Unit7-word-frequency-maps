import java.io.File;

import java.io.FileNotFoundException;

import java.util.ArrayList;

import java.util.HashMap;

import java.util.List;

import java.util.Map;

import java.util.Scanner;

import java.util.TreeMap;



public class WordFrequencyComparison {



    public static void main(String[] args) {

        // Change this path to "test.txt" while testing, then switch to your 200+ KB Gutenberg .txt file

        String filePath = "test.txt";



        List<String> words = loadWordsFromFile(filePath);

        if (words.isEmpty()) {

            System.out.println("No words loaded from file.");

            return;

        }



        long treeMapTimeNs = measureWithTreeMap(words);

        long hashMapTimeNs = measureWithHashMap(words);



        System.out.println("--- Timing Summary (ns) ---");

        System.out.println("TreeMap time: " + treeMapTimeNs + " ns (" + (treeMapTimeNs / 1_000_000.0) + " ms)");

        System.out.println("HashMap time: " + hashMapTimeNs + " ns (" + (hashMapTimeNs / 1_000_000.0) + " ms)");

    }



    private static List<String> loadWordsFromFile(String filePath) {

        List<String> words = new ArrayList<>();

        File file = new File(filePath);



        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNext()) {

                String rawToken = scanner.next();

                // Remove only commas, periods, question marks, and exclamation points

                String cleaned = rawToken.replaceAll("[,\\.\\?!]", "").toLowerCase();

                if (!cleaned.isEmpty()) {

                    words.add(cleaned);

                }

            }

        } catch (FileNotFoundException e) {

            System.out.println("File not found: " + filePath);

        }



        return words;

    }



    private static long measureWithTreeMap(List<String> words) {

        long startTime = System.nanoTime();



        Map<String, Integer> frequencyMap = new TreeMap<>();

        for (String word : words) {

            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);

        }



        printTopFiveLongWords(frequencyMap, "TreeMap");



        long endTime = System.nanoTime();

        return endTime - startTime;

    }



    private static long measureWithHashMap(List<String> words) {

        long startTime = System.nanoTime();



        Map<String, Integer> frequencyMap = new HashMap<>();

        for (String word : words) {

            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);

        }



        printTopFiveLongWords(frequencyMap, "HashMap");



        long endTime = System.nanoTime();

        return endTime - startTime;

    }



    // Finds top 5 words with length > 6 without sorting the entire map

    private static void printTopFiveLongWords(Map<String, Integer> map, String structureName) {

        System.out.println("Top 5 words (> 6 chars) using " + structureName + ":");

        List<String> alreadySelected = new ArrayList<>();



        for (int rank = 1; rank <= 5; rank++) {

            String bestWord = null;

            int bestCount = -1;



            for (Map.Entry<String, Integer> entry : map.entrySet()) {

                String word = entry.getKey();

                int count = entry.getValue();



                if (word.length() > 6 && !alreadySelected.contains(word)) {

                    if (count > bestCount) {

                        bestCount = count;

                        bestWord = word;

                    }

                }

            }



            if (bestWord != null) {

                alreadySelected.add(bestWord);

                System.out.println(rank + ". " + bestWord + ": " + bestCount);

            }

        }

    }

}
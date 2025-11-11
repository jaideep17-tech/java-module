import java.io.*;
import java.util.*;

public class DuplicateWordsFinder {
    public static void main(String[] args) {
        String inputFile = "input.txt"; // Replace with your file name
        Map<String, Integer> wordCount = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/Selfanalyzer.java"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split line into words using regex to handle punctuation
                String[] words = line.split("\\W+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        word = word.toLowerCase(); // Case-insensitive
                        wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
                    }
                }
            }


 // Print duplicate words
            System.out.println("Duplicate words in the file:");
            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
                if (entry.getValue() > 1) {
                    System.out.println(entry.getKey() + " → " + entry.getValue() + " times");
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
    }
}


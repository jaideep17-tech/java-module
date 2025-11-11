
import java.io.*;
import java.util.*;

public class UniqueWordsFinder {
    public static void main(String[] args) {
        String inputFile = ("My Name is jaideep"); 
        Set<String> uniqueWords = new HashSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split line into words using regex to handle punctuation
                String[] words = line.split("\\W+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        uniqueWords.add(word.toLowerCase()); // Case-insensitive
                    }
                }
            }

            // Print unique words
            System.out.println("Unique words in the file:");
            for (String word : uniqueWords) {
                System.out.println(word);
            }

            // Optional: Write to a file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("unique_words.txt"))) {
                for (String word : uniqueWords) {
                    writer.write(word);
                    writer.newLine();
                }
                System.out.println("Unique words written to unique_words.txt");
            }

        } catch (IOException e) {
            System.err.println("Error reading the file: " + e.getMessage());
        }
    }
}



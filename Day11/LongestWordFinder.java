import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LongestWordFinder {
    public static void main(String[] args) {
        String filePath = "C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/result.txt";
        String longestWord = "";
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\s+"); // Split line into words
                for (String word : words) {
                    if (word.length() > longestWord.length()) {
                        longestWord = word;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
        
        System.out.println("The longest word in the file is: " + longestWord);
    }
}

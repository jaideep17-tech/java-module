import java.io.*;

public class CaesarCipherFile {
    // Encrypt method
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                result.append((char) ((ch - 'A' + shift) % 26 + 'A'));
            } else if (Character.isLowerCase(ch)) {
                result.append((char) ((ch - 'a' + shift) % 26 + 'a'));
            } else {
                result.append(ch); // Non-alphabetic characters remain unchanged
            }
        }
        return result.toString();
    }

    // Decrypt method
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - shift); // Reverse shift
    }

    public static void main(String[] args) {
        String originalMessage = "Hello, Caesar Cipher using Files!";
        int shift = 3;

        // Encrypt and write to enc_message.txt
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("enc_message.txt"))) {
            String encrypted = encrypt(originalMessage, shift);
            writer.write(encrypted);
            System.out.println("Encrypted message written to enc_message.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Read from enc_message.txt and decrypt to dec_message.txt
        try (BufferedReader reader = new BufferedReader(new FileReader("enc_message.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("dec_message.txt"))) {

            String encryptedText = reader.readLine();
            String decrypted = decrypt(encryptedText, shift);
            writer.write(decrypted);
            System.out.println("Decrypted message written to dec_message.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

      

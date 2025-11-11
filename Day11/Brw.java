import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Brw {
    public static void main(String[] args) throws IOException {
         FileReader fr=new FileReader("C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/Selfanalyzer.java");
         BufferedReader br=new BufferedReader(fr);

         BufferedWriter bw=new BufferedWriter(new  FileWriter("C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/res.txt"));

         int lc=1;

         String line;
            while((line=br.readLine())!=null){
             
                lc++;
                bw.write("line"+lc+"  "+line);
                bw.newLine();
            }
            br.close();
            bw.close();
    }
}
    


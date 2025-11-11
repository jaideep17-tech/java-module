import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class First3 {
    public static void main(String[] args) throws IOException {
            FileReader fr=new FileReader("C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/Selfanalyzer.java");
         BufferedReader br=new BufferedReader(fr);

         BufferedWriter bw=new BufferedWriter(new  FileWriter("C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/result3.txt"));
          
         
         int lc=1;
         while(lc<4){
                String line=br.readLine();
                lc++;
                bw.write("line"+lc+"  "+line);
                
                bw.newLine();
         }
               br.close();
            bw.close();
    }
}

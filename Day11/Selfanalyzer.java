import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Selfanalyzer{
    public static void main(String[] args) throws IOException {
        FileReader fr=new FileReader("C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/Selfanalyzer.java");
        FileWriter fw=new FileWriter( "C:/Users/Hp/OneDrive/Desktop/jaideep/Ch.Jaideep/Day11/result.txt");
        int lc=0;
        int wc=0;            
        int cc=0;
        int x;

        while((x=fr.read())!=-1){
            cc++;

            if(x == ' ' || x == '\n' || x == '\t'){
                wc++;
            }
            if(x=='\n'){
                lc++;
            }
            

        }
        fr.close();
        fw.write("Character count: " + cc + "\n");
        fw.write("Word count: " + (wc + 1) + "\n");
        fw.write("Line count: " + (lc+ 1 ) + "\n");
        fw.close();
    }   
}    
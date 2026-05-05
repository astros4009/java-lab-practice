
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Reverse {
    public static void main(String[] args) throws IOException {
        
        // fis 은 File Input Stream의 약자임니다.
        FileInputStream fis = new FileInputStream("input.txt");
        
        // isr 는 Input Stream Reader의 약자입니다.
        InputStreamReader isr = new InputStreamReader(fis);
        
        // br 는 Buffered Reader 
        BufferedReader br = new BufferedReader(isr);
        
        
        ArrayList<String> lines = new ArrayList<>();
        String data; 
        
        while ((data = br.readLine()) != null) {
            lines.add(data);
        }
        
        br.close(); 
        isr.close(); 
        fis.close();


        // fos 는 File Output Stream 의 약자입니다.
        FileOutputStream fos = new FileOutputStream("output.txt");
        
        // osw 는 Output Stream Writer 의 약자입니다.
        OutputStreamWriter osw = new OutputStreamWriter(fos);
        
        // bw는 Buffered Writer 의 약자입니다.
        BufferedWriter bw = new BufferedWriter(osw);
        
        
        for (int i = lines.size() - 1; i >= 0; i--) {
            bw.write(lines.get(i));
            bw.newLine();           
        }
        
        bw.flush();
        bw.close(); 
        osw.close(); 
        fos.close();
    }
}

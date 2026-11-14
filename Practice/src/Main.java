import java.io.FileNotFoundException;
import java.io.*;
import java.util.Scanner;

class Main{
    public static void main() throws IOException {

        BufferedReader br = null;
        PrintWriter outputStream = null;
        try {
            br = new BufferedReader(new FileReader("in.txt"));
            outputStream = new PrintWriter(new FileOutputStream("out.txt"));
            String line = br.readLine();
            outputStream.println(line);
        } catch (FileNotFoundException e) {
            System.out.println("Error opening the file out.txt." + e.getMessage());
            System.exit(0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        String line = br.readLine();
        outputStream.println(line);
        outputStream.close();
        br.close();

    }


}


import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Ch58WriteFiles {

        // FileWriter = Good for small or medium-sized text files
        // BufferedWriter = Better performance for large amounts of text
        // PrintWriter = Best for structured data, like reports or logs
        // FileOutputStream = Best for binary files (e.g., images, audio files)
    public static void main(String[] args) {
        String filePath = "/Users/slayer/Desktop/test.txt";
        String textContent = """
                    I like pizza.
                    
                    It's really good!""";

        try(FileWriter writer = new FileWriter(filePath);){
            writer.write(textContent);
            System.out.println("File has been written.");
        }
        catch(FileNotFoundException e){
            System.out.println("Could not locate file location");
        }
        catch(IOException e){
            System.out.println("Could not write file");
        }
    }
}

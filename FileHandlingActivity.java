import java.io.File;

public class FileHandlingActivity {
    public static void main(String[] args) {
        // Your code here

        // a. Create main directory
        File directory = new File("JavaFileSystem");
        directory.mkdir();

        // b. Create three text files
        // "notes.txt, data.txt, log.txt"
        File notes = new File(directory, "notes.txt");
        File data = new File(directory, "data.txt");
        File log = new File(directory, "log.txt");
        // c. Write messages to files
        
        // d. Read and display file contents

        // e. Create backup directory

        // f. Copy contents to backup file

        // g. List all files in both directories
    }
}

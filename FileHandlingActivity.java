import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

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

        try {
            // c. Write messages to files
            FileWriter notesWriter = new FileWriter(notes);
            notesWriter
                    .write("These are my class notes for compsci. As u can see, they are empty.");
            FileWriter dataWriter = new FileWriter(data);
            dataWriter.write("Name: Matthew\nGrade: 12\nSSN:-1\nDOB: 3/17/2008");
            FileWriter logWriter = new FileWriter(log);
            logWriter.write("log(3)=3log(1)");
            notesWriter.close();
            dataWriter.close();
            logWriter.close();

            // d. Read and display file contents

            FileReader notesReader = new FileReader(notes);
            String notesStr = "";
            while (notesReader.ready()) {
                notesStr += (char) notesReader.read();
            }
            System.out.println(notesStr);

            FileReader dataReader = new FileReader(data);
            String dataStr = "";
            while (dataReader.ready()) {
                dataStr += (char) dataReader.read();
            }
            System.out.println(dataStr);

            FileReader logReader = new FileReader(log);
            String logStr = "";
            while (logReader.ready()) {
                logStr += (char) logReader.read();
            }
            System.out.println(logStr);

            // e. Create backup directory
            File backup = new File(directory, "Backup");
            backup.mkdir();

        } catch (IOException e) {
            System.out.println("gng u a bum for that");
        }



        

        // f. Copy contents to backup file

        // g. List all files in both directories
    }
}

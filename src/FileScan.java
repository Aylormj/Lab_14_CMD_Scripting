import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileScan {

    public static void main(String[] args) {

        File fileToScan = null;

        // 1️⃣ If command line argument exists, use it
        if (args.length > 0) {
            fileToScan = new File(args[0]);

            if (!fileToScan.exists()) {
                System.out.println("File not found: " + args[0]);
                return;
            }

        }
        // 2️⃣ Otherwise launch JFileChooser
        else {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                fileToScan = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected.");
                return;
            }
        }

        // 3️⃣ Scan the file
        scanFile(fileToScan);
    }

    private static void scanFile(File file) {
        int charCount = 0;
        int wordCount = 0;
        int lineCount = 0;

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineCount++;

                charCount += line.length();

                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }

            System.out.println("File: " + file.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (FileNotFoundException e) {
            System.out.println("Error reading file.");
        }
    }
}

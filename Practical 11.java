
import java.io.*;

class FileOperations {
    public static void main(String[] args) {

        try {
            // Create and write file
            FileWriter fw = new FileWriter("student.txt");

            fw.write("Welcome to Java File Handling\n");
            fw.write("This is a practical program.");

            fw.close();

            System.out.println("File written successfully.");

            // Read file
            FileReader fr = new FileReader("student.txt");

            int ch;

            System.out.println("File Contents:");

            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }

            fr.close();

            // Append data
            FileWriter fa = new FileWriter("student.txt", true);

            fa.write("\nFile handling completed.");

            fa.close();

            System.out.println("\nData appended successfully.");

            // File information
            File file = new File("student.txt");

            System.out.println("File Name: " + file.getName());
            System.out.println("File Exists: " + file.exists());
            System.out.println("File Size: " + file.length() + " bytes");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

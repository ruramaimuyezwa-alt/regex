import java.io.*;
import java.util.regex.*;

public class StudentFilter {

    public static void filterStudentsWithGrade5(File input, File output) throws IOException {

        Pattern pattern = Pattern.compile(".*\\b5\\b.*");

        BufferedReader reader = new BufferedReader(new FileReader(input));
        BufferedWriter writer = new BufferedWriter(new FileWriter(output));

        String line;

        while ((line = reader.readLine()) != null) {
            if (pattern.matcher(line).matches()) {
                writer.write(line);
                writer.newLine();
            }
        }

        reader.close();
        writer.close();
    }
}
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class SearchFile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if (!input.hasNextLine()) {
            input.close();
            return;
        }

        String[] command = input.nextLine().trim().split("\\s+", 3);
        if (command.length != 3 || !command[0].equals("search")) {
            System.err.println("Usage: search <pattern> <file>");
            input.close();
            return;
        }

        try {
            for (String line : Files.readAllLines(Path.of(command[2]))) {
                if (line.contains(command[1])) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read " + command[2]);
        }
        input.close();
        return;
    }
}
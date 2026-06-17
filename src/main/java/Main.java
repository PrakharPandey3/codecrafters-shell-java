
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    private static Path findExecutable(String command) {
        String pathEnv = System.getenv("PATH");

        for (String dir : pathEnv.split(File.pathSeparator)) {
            Path path = Path.of(dir, command);

            if (Files.exists(path) && Files.isExecutable(path)) {
                return path;
            }
        }

        return null;
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");

            String input = sc.nextLine();

            if (input.equals("exit")) {
                return;
            } else if (input.equals("pwd")) {
                System.out.println(System.getProperty("user.dir"));
            } else if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
            } else if (input.startsWith("type ")) {
                String command = input.substring(5);

                if (command.equals("exit")
                        || command.equals("echo")
                        || command.equals("type")
                        || command.equals("pwd")) {

                    System.out.println(command + " is a shell builtin");
                } else {
                    Path executable = findExecutable(command);

                    if (executable != null) {
                        System.out.println(command + " is " + executable);
                    } else {
                        System.out.println(command + ": not found");
                    }
                }
            } else {
                String[] parts = input.split("\\s+");
                String command = parts[0];

                Path executable = findExecutable(command);

                if (executable == null) {
                    System.out.println(command + ": command not found");
                } else {
                    ProcessBuilder pb = new ProcessBuilder(parts);

                    pb.inheritIO();

                    Process process = pb.start();
                    process.waitFor();
                }
            }
        }
    }
}

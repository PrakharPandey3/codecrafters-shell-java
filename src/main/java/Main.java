
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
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

    private static List<String> parseCommand(String input) {
        List<String> args = new ArrayList<>();

        StringBuilder current = new StringBuilder();
        boolean inSingleQuotes = false;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (ch == '\'') {
                inSingleQuotes = !inSingleQuotes;
            } else if (Character.isWhitespace(ch) && !inSingleQuotes) {
                if (current.length() > 0) {
                    args.add(current.toString());
                    current.setLength(0);
                }
            } else {
                current.append(ch);
            }
        }

        if (current.length() > 0) {
            args.add(current.toString());
        }

        return args;
    }

    public static void main(String[] args) throws Exception {
        Path currentDirectory = Path.of(System.getProperty("user.dir"));
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");

            String input = sc.nextLine();

            if (input.equals("exit")) {
                return;
            } else if (input.startsWith("cd ")) {
                String dir = input.substring(3);

                Path target;

                if (dir.equals("~")) {
                    target = Path.of(System.getenv("HOME"));
                } else if (Path.of(dir).isAbsolute()) {
                    target = Path.of(dir);
                } else {
                    target = currentDirectory.resolve(dir);
                }

                target = target.normalize();

                if (Files.exists(target) && Files.isDirectory(target)) {
                    currentDirectory = target;
                } else {
                    System.out.println("cd: " + dir + ": No such file or directory");
                }
            } else if (input.equals("pwd")) {
                System.out.println(currentDirectory.toAbsolutePath());
            }
            List<String> parts = parseCommand(input);

            if (!parts.isEmpty() && parts.get(0).equals("echo")) {
                for (int i = 1; i < parts.size(); i++) {
                    if (i > 1) {
                        System.out.print(" ");
                    }
                    System.out.print(parts.get(i));
                }
                System.out.println();
            } else if (input.startsWith("type ")) {
                String command = input.substring(5);

                if (command.equals("exit")
                        || command.equals("echo")
                        || command.equals("type")
                        || command.equals("pwd")
                        || command.equals("cd")) {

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
                // List<String> parts = parseCommand(input);
                String command = parts.get(0);

                Path executable = findExecutable(command);

                if (executable == null) {
                    System.out.println(command + ": command not found");
                } else {
                    ProcessBuilder pb = new ProcessBuilder(parts);
                    pb.directory(currentDirectory.toFile());

                    pb.inheritIO();

                    Process process = pb.start();
                    process.waitFor();
                }
            }
        }
    }
}

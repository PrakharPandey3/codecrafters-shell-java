import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("$ ");            
            String n = sc.nextLine();
            if(n.equals("exit")){
                return;
            }
            else if(n.startsWith("echo ")){
                System.out.println(n.substring(5));
            }
            else if(n.startsWith("type ")){
                if(n.substring(5).equals("exit") || n.substring(5).equals("echo") || n.substring(5).equals("type")){
                    System.out.println(n.substring(5) + " is a shell builtin");
                }else{
                    String pathEnv = System.getenv("PATH");
                    boolean found = false;
                    for(String dir : pathEnv.split(File.pathSeparator)){
                        Path path = Path.of(dir, n.substring(5));
                        if(Files.exists(path) && Files.isExecutable(path)){
                            System.out.println(n.substring(5) + " is " + path);
                            found = true;
                            break;
                        }
                    }
                    if(!found){
                        System.out.println(n.substring(5) + ": not found");
                    }
                }
            }
            else{
                System.out.println(n + ":" + " command not found");
            }
        }
    }
}

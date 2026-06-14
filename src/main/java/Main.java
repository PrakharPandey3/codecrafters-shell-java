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
                    System.out.println(n.substring(5) + ": not found");
                }
            }
            else{
                System.out.println(n + ":" + " command not found");
            }
        }
    }
}

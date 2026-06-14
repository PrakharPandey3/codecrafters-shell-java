import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("$ ");            
            String n = sc.next();
            if(n.equals("exit")){
                return;
            }
            else if(n.contains("echo")){
                System.out.println(n.substring(5, n.length()));
            }
            else{
                System.out.println(n + ":" + " command not found");
            }
        }
    }
}

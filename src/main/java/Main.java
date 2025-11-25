import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc  = new Scanner(System.in);
        while(true){
            System.out.print("$ ");
            String input = sc.nextLine();
            String textArr[] = input.split(" ");
            if(textArr[0].equals("echo")){
                System.out.println(input.split(" ", 2)[1]);
            }
            else if(input.equals("exit")){
                break;
            }
           else System.out.println(input+": command not found");
        }


    }
}

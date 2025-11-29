import enums.InbuildCommand;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc  = new Scanner(System.in);
        while(true){
            System.out.print("$ ");
            String input = sc.nextLine();
            String textArr[] = input.split(" ");
            if(textArr[0].equals("type")){
                String command = (textArr != null && textArr.length > 1 && textArr[1] != null)
                        ? textArr[1]
                        : " ";
                InbuildCommand inbuildCommand =  InbuildCommand.fromString(command);
                if(inbuildCommand!=null){
                    System.out.println(command+ " is a shell builtin");
                }
                else{
                    System.out.println("invalid_command: not found");
                }
            }
            else if(textArr[0].equals("echo")){
                for (int i = 1; i < textArr.length; i++) {
                    System.out.print(textArr[i] + " ");
                }
                System.out.println(); // end line
            }
            else if(input.equals("exit")){
                break;
            }
           else {
               System.out.println(input+": command not found");

            }
        }


    }
}

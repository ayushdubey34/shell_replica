import enums.InbuildCommand;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc  = new Scanner(System.in);
        while(true){

            //System.out.println("path is: "+pathEnv);
            System.out.print("$ ");

            String input = sc.nextLine();
            String textArr[] = input.split(" ");
            if(textArr[0].equals("type")){
                if(textArr.length>1){
                    String[] commandWords = Arrays.copyOfRange(textArr, 1, textArr.length);

                    // Join the sub-array elements back into a single string separated by spaces
                    String command = String.join(" ", commandWords);
                    InbuildCommand inbuildCommand =  InbuildCommand.fromString(command);
                    if(inbuildCommand!=null){
                        System.out.println(command+ " is a shell builtin");
                    }
                    else{
                        InbuildCommand.excecutableFile(command);
                    }
                }
                else{
                    // Case 2: Only "type" was entered
                    System.out.println("Usage: type <command_name>");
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

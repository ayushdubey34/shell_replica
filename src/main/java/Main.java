import enums.InbuildCommand;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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
                String[] parts = input.split("\\s+");
                runCommand(parts);
//               System.out.println(input+": command not found");

            }
        }


    }

    private static void runCommand(String[] parts) {
        String exe = findExecutable(parts[0]);
        if (exe == null) {
            System.out.println(parts[0] + ": command not found");
            return;
        }
        List<String> cmd = new ArrayList<>();
        cmd.add(parts[0]);
        for (int i=1;i<parts.length;i++){
            cmd.add(parts[i]);
        }
        ProcessBuilder pb = new ProcessBuilder(cmd);
        pb.redirectErrorStream(true);
        try {
            Process proc = pb.start();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(proc.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            proc.waitFor();
        } catch (Exception e) {
            System.out.println("Execution error: " + e.getMessage());
        }
    }

    private static String findExecutable(String part) {
        String pathEnv = System.getenv("PATH");
        if (pathEnv == null || pathEnv.isEmpty()) {
            //System.out.println(part + ": not found");
            return null;
        }
        String directories[] = pathEnv.split(File.pathSeparator);
        for (String directory : directories) {
            File file = new File(directory, part);

            // Check if file exists and has execute permissions
            if (file.exists() && file.canExecute()) {
                //System.out.println(command + " is " + file.getAbsolutePath());
                return file.getAbsolutePath();
            }
        }
        return null;
    }

}

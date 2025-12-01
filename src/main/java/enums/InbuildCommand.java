package enums;

import java.io.File;

public enum InbuildCommand {
    type,
    exit,
    echo;

    public static InbuildCommand fromString(String command){
        for(InbuildCommand inbuildCommand:InbuildCommand.values()){
            if(inbuildCommand.name().equalsIgnoreCase(command)){
                return inbuildCommand;
            }
        }
        return null;
    }
    public static void excecutableFile(String command){
        String pathEnv = System.getenv("PATH");
        if (pathEnv == null || pathEnv.isEmpty()) {
            System.out.println(command + ": not found");
            return ;
        }
        String directories[] = pathEnv.split(File.pathSeparator);
        for (String directory : directories) {
            File file = new File(directory, command);

            // Check if file exists and has execute permissions
            if (file.exists() && file.canExecute()) {
                System.out.println(command + " is " + file.getAbsolutePath());
                return ;
            }
        }
        System.out.println(command + ": not found");
        return;
    }
}

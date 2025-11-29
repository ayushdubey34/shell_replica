package enums;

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
}

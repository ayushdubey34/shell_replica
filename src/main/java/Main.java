import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        boolean flag =  true;
        while(flag){
            System.out.print("$ ");
            Scanner sc  = new Scanner(System.in);
            String input = sc.nextLine();
            String textArr[] = input.split(" ");
            if(textArr[0].equals("echo")){
                for (int i = 1; i < textArr.length; i++) {
                    System.out.print(textArr[i] + " ");
                }
                System.out.println(); // end line
            }
            else if(input.equals("exit")){
                break;
            }
           else System.out.println(input+": command not found");
        }


    }
}

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Scanner reader;
    private Container firstContainer;
    private Container secondContainer;


    public UserInterface(Scanner scanner){
        this.reader = scanner;
        firstContainer = new Container();
        secondContainer = new Container();
    }

    public void start() {
        while (true) {
            System.out.println("First: " + firstContainer.getState() + "/100\n" +
                    "Second: " + secondContainer.getState() + "/100");

            String input = reader.nextLine();
            if (input.equals("quit")) {
                break;
            }
            String[] parts = input.split(" ");
            String command = parts[0];
            int amount = Integer.valueOf(parts[1]);
            if (command.equals("add")) {
                firstContainer.addd(amount);
            } else if (command.equals("move")) {
                firstContainer.move(amount, secondContainer);
            }else if (command.equals("remove")){
                secondContainer.remove(amount);
            }

        }
    }
}

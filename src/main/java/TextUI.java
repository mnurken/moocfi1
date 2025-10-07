import java.util.Scanner;

public class TextUI {
    private Scanner scanner;
    private SimpleDictionary simpleDictionary;

    public TextUI(Scanner scanner, SimpleDictionary simpleDictionary){
        this.scanner = scanner;
        this.simpleDictionary = simpleDictionary;
    }

    public void start(){
        while (true) {
            System.out.print("Command: ");
            String input = this.scanner.nextLine();
            if (input.equals("end")) {
                break;
            }
            if (input.equals("add")){
                System.out.print("Word: ");
                String inputWord = this.scanner.nextLine() + "\n";
                System.out.print("Translation: ");
                String inputTranslation = this.scanner.nextLine() + "\n";
                simpleDictionary.add(inputWord, inputTranslation);
            }

        }
        System.out.println("Bye bye!");
    }


}


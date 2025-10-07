import java.util.ArrayList;
import java.util.Scanner;
import java.nio.file.Paths;
import java.util.WeakHashMap;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        Container container = new Container();
        UserInterface ui = new UserInterface(reader);
        ui.start();
    }
}

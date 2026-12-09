import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker
{
    private static final String MENU_PATTERN = "[AaDdIiPpQq]";

    public static void main(String[] args)
    {
        Scanner console = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        do
        {
            displayListAndMenu(list);
            String choice = SafeInput.getRegExString(console, "Enter a command", MENU_PATTERN);

            switch (choice.toUpperCase())
            {
                case "A":
                    addItem(console, list);
                    break;
                case "D":
                    deleteItem(console, list);
                    break;
                case "I":
                    insertItem(console, list);
                    break;
                case "P":
                    printList(list);
                    break;
                case "Q":
                    done = confirmQuit(console);
                    break;
            }
        } while (!done);

        System.out.println("\nGoodbye!");
    }

    private static void addItem(Scanner console, ArrayList<String> list)
    {
        String item = SafeInput.getNonZeroLenString(console, "Enter the item to add");

        list.add(item);
        System.out.println("\nAdded \"" + item + "\" to the end of the list.");
    }

    private static void deleteItem(Scanner console, ArrayList<String> list)
    {
        if (list.isEmpty())
        {
            System.out.println("\nThe list is empty, so there is nothing to delete.");
            return;
        }

        int number = SafeInput.getRangedInt(console,
                "Enter the number of the item to delete", 1, list.size());
        String removed = list.remove(number - 1);

        System.out.println("\nDeleted item " + number + ": \"" + removed + "\"");
    }

    private static void insertItem(Scanner console, ArrayList<String> list)
    {
        String item = SafeInput.getNonZeroLenString(console, "Enter the item to insert");
        int number = SafeInput.getRangedInt(console,
                "Enter the position for the new item", 1, list.size() + 1);

        list.add(number - 1, item);
        System.out.println("\nInserted \"" + item + "\" at position " + number + ".");
    }

    private static void printList(ArrayList<String> list)
    {
        System.out.println("\nPrinting the list:");
        displayNumberedList(list);
    }

    private static boolean confirmQuit(Scanner console)
    {
        return SafeInput.getYNConfirm(console, "Are you sure you want to quit?");
    }

    private static void displayListAndMenu(ArrayList<String> list)
    {
        System.out.println("\n==============================");
        System.out.println("Your list:");
        displayNumberedList(list);
        System.out.println("------------------------------");
        System.out.println("A - Add an item to the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit the program");
    }

    private static void displayNumberedList(ArrayList<String> list)
    {
        if (list.isEmpty())
        {
            System.out.println("  (the list is empty)");
            return;
        }

        for (int i = 0; i < list.size(); i++)
        {
            System.out.println("  " + (i + 1) + ". " + list.get(i));
        }
    }
}
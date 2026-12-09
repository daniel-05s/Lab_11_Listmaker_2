import java.util.Scanner;


public class SafeInput
{

    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }


    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline from the pipe
                done = true;
            }
            else
            {
                trash = pipe.nextLine(); // read the bad input
                System.out.println("You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double retDouble = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // clear the newline from the pipe
                done = true;
            }
            else
            {
                trash = pipe.nextLine(); // read the bad input
                System.out.println("You must enter a number, not: " + trash);
            }
        } while (!done);

        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // clear the newline from the pipe
                if (retInt >= low && retInt <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Out of range: " + retInt
                            + ". Enter a value from " + low + " to " + high + ".");
                }
            }
            else
            {
                trash = pipe.nextLine(); // read the bad input
                System.out.println("You must enter an integer, not: " + trash);
            }
        } while (!done);

        return retInt;
    }


    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retDouble = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // clear the newline from the pipe
                if (retDouble >= low && retDouble <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("Out of range: " + retDouble
                            + ". Enter a value from " + low + " to " + high + ".");
                }
            }
            else
            {
                trash = pipe.nextLine(); // read the bad input
                System.out.println("You must enter a number, not: " + trash);
            }
        } while (!done);

        return retDouble;
    }


    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean retVal = false;
        boolean done = false;
        String response = "";

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();
            if (response.equalsIgnoreCase("Y"))
            {
                retVal = true;
                done = true;
            }
            else if (response.equalsIgnoreCase("N"))
            {
                retVal = false;
                done = true;
            }
            else
            {
                System.out.println("Please enter Y or N, not: " + response);
            }
        } while (!done);

        return retVal;
    }
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();
            if (response.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Input '" + response + "' does not match the pattern " + regEx);
            }
        } while (!done);

        return response;
    }


    public static void prettyHeader(String msg)
    {
        final int WIDTH = 60;
        final int EDGE = 3;
        int inner = WIDTH - 2 * EDGE;                  // room between the edge stars
        int leftPad = (inner - msg.length()) / 2;      // spaces before the message
        int rightPad = inner - msg.length() - leftPad; // spaces after the message

        // top row
        printRepeated('*', WIDTH);
        System.out.println();

        // message row
        printRepeated('*', EDGE);
        printRepeated(' ', leftPad);
        System.out.print(msg);
        printRepeated(' ', rightPad);
        printRepeated('*', EDGE);
        System.out.println();

        // bottom row
        printRepeated('*', WIDTH);
        System.out.println();
    }


    private static void printRepeated(char ch, int count)
    {
        for (int i = 0; i < count; i++)
        {
            System.out.print(ch);
        }
    }
}
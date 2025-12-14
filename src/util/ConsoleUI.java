package util;

import java.util.Scanner;
import java.math.BigDecimal;

/**
 * Console UI helpers: colors, prompts, input validation.
 */
public final class ConsoleUI {
    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String YELLOW = "\u001B[1;33m";
    public static final String GREEN = "\u001B[1;32m";
    public static final String RED = "\u001B[1;31m";
    public static final String CYAN = "\u001B[1;36m";

    private static final Scanner SC = new Scanner(System.in);

    private ConsoleUI() {}

    public static void header(String title) {
        System.out.println(YELLOW + BOLD + "=== " + title + " ===" + RESET);
    }

    public static void info(String msg) {
        System.out.println(GREEN + msg + RESET);
    }

    public static void warn(String msg) {
        System.out.println(YELLOW + msg + RESET);
    }

    public static void error(String msg) {
        System.out.println(RED + "Error: " + msg + RESET);
    }

    public static void prompt(String msg) {
        System.out.print(CYAN + msg + ": " + RESET);
    }

    public static String readLine() {
        return SC.nextLine().trim();
    }

    public static int readInt(String promptMsg) {
        while (true) {
            prompt(promptMsg);
            String s = readLine();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException ex) {
                error("Please enter a valid integer.");
            }
        }
    }

    public static BigDecimal readBigDecimal(String promptMsg) {
        while (true) {
            prompt(promptMsg);
            String s = readLine();
            try {
                BigDecimal bd = new BigDecimal(s);
                if (bd.compareTo(BigDecimal.ZERO) < 0) {
                    error("Value cannot be negative.");
                    continue;
                }
                return bd;
            } catch (NumberFormatException ex) {
                error("Please enter a valid number (e.g., 12.5).");
            }
        }
    }

    public static String readNonEmpty(String promptMsg) {
        while (true) {
            prompt(promptMsg);
            String s = readLine();
            if (s.isEmpty()) {
                error("Input cannot be empty.");
            } else {
                return s;
            }
        }
    }

    public static void divider() {
        System.out.println(CYAN + "----------------------------------------" + RESET);
    }

    public static void pause() {
        System.out.print(CYAN + "Press Enter to continue..." + RESET);
        readLine();
    }
}

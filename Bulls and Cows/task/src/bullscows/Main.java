package bullscows;

import java.util.*;

public class Main {
  private static final String SYMBOLS = "0123456789abcdefghijklmnopqrstuvwxyz";

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Ask for length
    System.out.println("Input the length of the secret code:");
    String lengthInput = scanner.nextLine().trim();
    int length;
    if (!isNumeric(lengthInput)) {
      System.out.printf("Error: \"%s\" isn't a valid number.%n", lengthInput);
      return;
    }
    length = Integer.parseInt(lengthInput);

    // Ask for number of symbols
    System.out.println("Input the number of possible symbols in the code:");
    String symbolsInput = scanner.nextLine().trim();
    int symbols;
    if (!isNumeric(symbolsInput)) {
      System.out.printf("Error: \"%s\" isn't a valid number.%n", symbolsInput);
      return;
    }
    symbols = Integer.parseInt(symbolsInput);

    // Validation
    if (length <= 0) {
      System.out.println("Error: length must be greater than 0.");
      return;
    }
    if (symbols <= 0) {
      System.out.println("Error: number of possible symbols must be greater than 0.");
      return;
    }
    if (length > symbols) {
      System.out.printf("Error: it's not possible to generate a code with a length of %d with %d unique symbols.%n",
          length, symbols);
      return;
    }
    if (symbols > SYMBOLS.length()) {
      System.out.printf("Error: maximum number of possible symbols in the code is %d (0-9, a-z).%n", SYMBOLS.length());
      return;
    }

    // Generate secret code
    String secret = generateSecretCode(length, symbols);
    String mask = "*".repeat(length);

    String rangeDescription;
    if (symbols <= 10) {
      rangeDescription = String.format("(0-%c)", SYMBOLS.charAt(symbols - 1));
    } else {
      rangeDescription = String.format("(0-9, a-%c)", SYMBOLS.charAt(symbols - 1));
    }

    System.out.printf("The secret is prepared: %s %s.%n", mask, rangeDescription);
    System.out.println("Okay, let's start a game!");

    playGame(scanner, secret, symbols);
  }

  private static String generateSecretCode(int length, int symbols) {
    List<Character> pool = new ArrayList<>();
    for (int i = 0; i < symbols; i++) {
      pool.add(SYMBOLS.charAt(i));
    }
    Collections.shuffle(pool);
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < length; i++) {
      sb.append(pool.get(i));
    }
    return sb.toString();
  }

  private static void playGame(Scanner scanner, String secret, int symbols) {
    int turn = 1;
    while (true) {
      System.out.printf("Turn %d:%n", turn++);
      String guess = scanner.nextLine().trim();

      // Validate guess length
      if (guess.length() != secret.length()) {
        System.out.printf("Error: your guess must be %d characters long.%n", secret.length());
        return;
      }

      // Validate guess symbols
      for (char c : guess.toCharArray()) {
        if (SYMBOLS.indexOf(c) == -1 || SYMBOLS.indexOf(c) >= symbols) {
          System.out.printf("Error: \"%s\" contains invalid symbol(s).%n", guess);
          return;
        }
      }

      String grade = gradeGuess(secret, guess);
      System.out.println("Grade: " + grade);

      if (guess.equals(secret)) {
        System.out.println("Congratulations! You guessed the secret code.");
        break;
      }
    }
  }

  private static String gradeGuess(String secret, String guess) {
    int bulls = 0;
    int cows = 0;

    for (int i = 0; i < guess.length(); i++) {
      char g = guess.charAt(i);
      if (g == secret.charAt(i)) {
        bulls++;
      } else if (secret.indexOf(g) != -1) {
        cows++;
      }
    }

    if (bulls == 0 && cows == 0) {
      return "None";
    }
    if (bulls > 0 && cows > 0) {
      return String.format("%d bull%s and %d cow%s", bulls, bulls > 1 ? "s" : "", cows, cows > 1 ? "s" : "");
    }
    if (bulls > 0) {
      return String.format("%d bull%s", bulls, bulls > 1 ? "s" : "");
    }
    return String.format("%d cow%s", cows, cows > 1 ? "s" : "");
  }

  private static boolean isNumeric(String str) {
    if (str == null || str.isEmpty()) return false;
    for (char c : str.toCharArray()) {
      if (!Character.isDigit(c)) return false;
    }
    return true;
  }
}
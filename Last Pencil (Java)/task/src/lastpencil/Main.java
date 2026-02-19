package lastpencil;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final PencilGame pencilGame = new PencilGame();
        pencilGame.play();
    }
}

class PencilGame {
    private final String[] registeredPlayerNames = new String[]{"Jack", "Joe"};
    private final int[] possibleNumberOfPencilsToRemove = new int[]{1, 2, 3};
    private final Scanner scanner;
    private final String botPlayer;

    private int numberOfPencils;
    private String activePlayer;

    public PencilGame() {
        this.scanner = new Scanner(System.in);
        this.botPlayer = registeredPlayerNames[1];
    }

    public void play() {
        startGame();
        playGame();
        finishGame();
    }

    private void startGame() {
        System.out.println("How many pencils would you like to use:");
        numberOfPencils = selectNumberOfPencils();

        System.out.printf("Who will be the first (%s, %s):\n", registeredPlayerNames[0], registeredPlayerNames[1]);
        activePlayer = selectStartingPlayer();
    }

    private void playGame() {
        System.out.println("|".repeat(Math.max(0, numberOfPencils)));
        System.out.println(activePlayer + " turn!");

        while (numberOfPencils > 0) {
            int pencilsToRemove;

            // Check if it is the bot's turn
            if (activePlayer.equals(botPlayer)) {
                pencilsToRemove = calculateBotMove();
                System.out.println(pencilsToRemove); // Output the bot's choice
            } else {
                pencilsToRemove = selectNumberOfPencilsToRemove();
            }

            removePencils(pencilsToRemove);

            switchPlayer(activePlayer);

            if (numberOfPencils == 0) {
                break;
            } else {
                System.out.printf("%s turn!\n", activePlayer);
            }
        }
    }

    private void finishGame() {
        System.out.println(activePlayer + " won!");
    }

    private void removePencils(int pencilsToRemove) {
        int modifiedPencils = numberOfPencils - pencilsToRemove;

        System.out.println("|".repeat(Math.max(0, modifiedPencils)));

        numberOfPencils = modifiedPencils;
    }

    private void switchPlayer(String playerName) {
        if (playerName.equals(registeredPlayerNames[0])) {
            activePlayer = registeredPlayerNames[1];
        } else {
            activePlayer = registeredPlayerNames[0];
        }
    }

    private int selectNumberOfPencils() {
        int pencils;

        while (true) {
            try {
                pencils = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("The number of pencils should be numeric");
                continue;
            }

            if (pencils == 0) {
                System.out.println("The number of pencils should be positive");
            } else if (pencils < 0) {
                System.out.println("The number of pencils should be numeric");
            } else {
                return pencils;
            }
        }
    }

    private String selectStartingPlayer() {
        while (true) {
            String playerName = scanner.next();

            if (!playerName.equals(registeredPlayerNames[0]) && !playerName.equals(registeredPlayerNames[1])) {
                System.out.println("Choose between " + registeredPlayerNames[0] + " and " + registeredPlayerNames[1]);
            } else {
                return playerName;
            }
        }
    }

    private int selectNumberOfPencilsToRemove() {
        while (true) {
            int pencilsToRemove;

            try {
                pencilsToRemove = Integer.parseInt(scanner.next());
            } catch (NumberFormatException e) {
                System.out.println("Possible values '1', '2' or '3'");
                continue;
            }

            if (Arrays.stream(possibleNumberOfPencilsToRemove).noneMatch(val -> val == pencilsToRemove)) {
                System.out.println("Possible values '1', '2' or '3'");
            } else if (pencilsToRemove > numberOfPencils) {
                System.out.println("Too many pencils taken");
            } else {
                return pencilsToRemove;
            }
        }
    }
    // Bot Logic Implementation
    private int calculateBotMove() {
        if (numberOfPencils == 1) {
            return 1;
        }

        // Winning strategy logic
        int remainder = numberOfPencils % 4;
        if (remainder == 0) {
            return 3;
        } else if (remainder == 3) {
            return 2;
        } else if (remainder == 2) {
            return 1;
        } else {
            // remainder == 1 (The bot is in a losing position, take 1 pencil as a fallback)
            return 1;
        }
    }
}


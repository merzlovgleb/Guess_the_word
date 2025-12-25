import java.util.Scanner;

public class Main {
    enum GuessResult {
        CORRECT("В слове присутствует буква: "),
        INCORRECT("Буквы нет в слове."),
        WIN("Поздравляем, вы угадали слово!"),
        LOSE("Попытки закончились. Вы проиграли. Загаданное слово было: ");

        public final String message;

        GuessResult(String message) {
            this.message = message;
        }

        public String getMessage() {
            return message;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String word = "TOYOTA";
        StringBuilder guessedWord = new StringBuilder("______");
        int attemptsLeft = 5;
        System.out.println("Добро пожаловать в игру \"ПАЛАЧ\"!");
        System.out.println("Давайте поиграем в эту игру");

        while (attemptsLeft > 0 && guessedWord.toString().contains("_")) {
            System.out.println(guessedWord);
            System.out.print("Ваше предположение: ");
            char guess = scanner.next().toUpperCase().charAt(0);

            if (word.contains(Character.toString(guess))) {
                System.out.println(GuessResult.CORRECT.getMessage() + guess);
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        guessedWord.setCharAt(i, guess);
                    }
                }
            } else {
                attemptsLeft--;
                System.out.println(GuessResult.INCORRECT.getMessage());
            }

            System.out.println("У вас осталось " + attemptsLeft + " попыток.");
        }

        if (guessedWord.toString().equals(word)) {
            System.out.println(GuessResult.WIN.getMessage() + guessedWord);
        } else {
            System.out.println(GuessResult.LOSE.getMessage() + word);
        }

        scanner.close();
    }
}



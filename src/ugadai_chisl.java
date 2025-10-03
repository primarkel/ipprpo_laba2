import java.util.Scanner;

public class ugadai_chisl {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secret = 42;
        System.out.println("Я загадал число от 1 до 100. Попробуй угадать!");

        while (true) {
            int guess = scanner.nextInt();
            if (guess < secret) {
                System.out.println("Мало");
            } else if (guess > secret) {
                System.out.println("Много");
            } else {
                System.out.println("Верно!");
                break;
            }
        }
        scanner.close();
    }
}

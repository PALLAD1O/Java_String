import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, Charset.forName("CP866"));
        TextProcessor processor = new TextProcessor();
        String outputFileName = "result_variant2.txt";
        while (true) {
            System.out.println("\nВведите блок текста на русском или английском языке:");
            String input = scanner.nextLine();
            CustomString myString = new CustomString(input);
            String[] words = processor.extractWords(myString);
            if (words.length == 0) {
                System.out.println("В введенном тексте не найдено ни одного слова.");
            } else {
                processor.sortWordsAlphabetically(words);
                String longest = processor.findLongestWord(words);
                String shortest = processor.findShortestWord(words);
                String report = processor.buildReport(myString, words, longest, shortest);
                System.out.println("\n" + report);
                processor.saveToFile(outputFileName, report);
            }
            System.out.print("\nХотите ввести новый текст? (1 - Да, 0 - Выход): ");
            String choice = scanner.nextLine().trim();
            if (choice.equals("0") || choice.equalsIgnoreCase("нет") || choice.equalsIgnoreCase("exit")) {
                System.out.println("Работа программы завершена.");
                break;
            }
        }
        scanner.close();
    }
}
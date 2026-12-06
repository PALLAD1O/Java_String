import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.Collator;
import java.util.Arrays;
import java.util.Locale;

public class TextProcessor {

	public String[] extractWords(CustomString customString) {
		String rawText = customString.getText();
		if (rawText == null || rawText.isEmpty()) {
			return new String[0];
		}
		String cleaned = rawText.trim().replaceAll("[^\\p{L}]+", " ").trim();
		if (cleaned.isEmpty()) {
			return new String[0];
		}
		return cleaned.split("\\s+");
	}

	public void sortWordsAlphabetically(String[] words) {
		Collator collator = Collator.getInstance(new Locale("ru", "RU"));
		collator.setStrength(Collator.PRIMARY);
		Arrays.sort(words, collator);
	}

	public String findLongestWord(String[] words) {
		if (words.length == 0)
			return "";
		String longest = words[0];
		for (String word : words) {
			if (word.length() > longest.length()) {
				longest = word;
			}
		}
		return longest;
	}

	public String findShortestWord(String[] words) {
		if (words.length == 0)
			return "";
		String shortest = words[0];
		for (String word : words) {
			if (word.length() < shortest.length()) {
				shortest = word;
			}
		}
		return shortest;
	}

	public String buildReport(CustomString customString, String[] sortedWords, String longest, String shortest) {
		StringBuilder sb = new StringBuilder();
		sb.append("\t\t\tРезультат обработки текста\n");
		sb.append("Исходный текст:\n").append(customString.getText()).append("\n\n");
		sb.append("Отсортированный список слов (").append(sortedWords.length).append(" шт.):\n");
		for (int i = 0; i < sortedWords.length; i++) {
			sb.append(i + 1).append(". ").append(sortedWords[i]).append("\n");
		}
		sb.append("\nСлово максимальной длины: ").append(longest).append(" (длина: ").append(longest.length())
				.append(")\n");
		sb.append("Слово минимальной длины: ").append(shortest).append(" (длина: ").append(shortest.length())
				.append(")\n");
		return sb.toString();
	}

	public void saveToFile(String fileName, String content) {
		try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {
			writer.println(content);
		} catch (IOException e) {
			System.err.println("Ошибка при записи в файл: " + e.getMessage());
		}
	}
}
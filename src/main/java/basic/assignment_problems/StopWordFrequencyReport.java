package basic.assignment_problems;

import java.util.*;

    public class StopWordFrequencyReport {

        static void printFilteredWordFrequency(String feedback) {

            // Convert to lowercase
            feedback = feedback.toLowerCase();

            // Remove punctuation
            feedback = feedback.replace(".", "");
            feedback = feedback.replace(",", "");

            // Split into words
            String[] words = feedback.split("\\s+");

            // Stop words
            String[] stopWords = {
                    "the", "was", "and", "a", "is", "of", "in"
            };

            HashMap<String, Integer> frequency = new HashMap<>();

            for (String word : words) {

                boolean isStopWord = false;

                // Check if word is a stop word
                for (String stopWord : stopWords) {

                    if (word.equals(stopWord)) {
                        isStopWord = true;
                        break;
                    }
                }

                if (isStopWord) {
                    continue;
                }

                frequency.put(
                        word,
                        frequency.getOrDefault(word, 0) + 1
                );
            }

            // Convert entries to list
            List<Map.Entry<String, Integer>> entries =
                    new ArrayList<>(frequency.entrySet());

            // Sort by frequency descending
            entries.sort(
                    (a, b) -> b.getValue() - a.getValue()
            );

            // Print result
            for (Map.Entry<String, Integer> entry : entries) {

                System.out.println(
                        entry.getKey() + ": " + entry.getValue()
                );
            }
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter feedback:");

            String feedback = sc.nextLine();

            printFilteredWordFrequency(feedback);

            sc.close();
        }

}

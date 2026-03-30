package dsa;

import java.util.HashMap;
import java.util.Map;

public class Task08MediumWordFrequencyMap {
    public static void main(String[] args) {

        String sentence = "Alice is a girl, and HUSEYN is a boy. Alice is smart! ,huseyn huseYn , Huseyn";

        sentence = sentence.toLowerCase().replaceAll("[^a-z ]", "");

        String[] words = sentence.split("\\s+");

        Map<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequencies:");

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        String mostFrequentWord = "";
        int maxCount = 0;

        for(Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentWord = entry.getKey();
            }
        }

        System.out.println("\nMost frequent word: " + mostFrequentWord);
        System.out.println("Frequency: " + maxCount);
    }
}

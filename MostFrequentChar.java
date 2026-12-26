import java.util.LinkedHashMap;
import java.util.Map;

//Input: "success" → Output: s-3 
public class MostFrequentChar {
    public static void main(String[] args) {
        String s = "success";
        Map<Character, Integer> hm = new LinkedHashMap<>();
        // Count each character in the string and store it in the hashmap
        for (char c : s.toCharArray()) {
            hm.merge(c, 1, Integer::sum);

        }
        // Find the most frequent character
        char mostFrequentChar = 0;
        int maxCount = 0;
        // Iterate through the hashmap to find the character with the highest count
        for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentChar = entry.getKey();
            }
        }
        // Print the most frequent character and its count
        System.out.println(mostFrequentChar + "-" + maxCount);
    }
}

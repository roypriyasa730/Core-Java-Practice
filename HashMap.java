
//Input: "adeeba"
//Expected output: a-2 d-1 e-2 b-1
import java.util.LinkedHashMap;
import java.util.Map;

public class HashMap {
    public static void main(String[] args) {
        String s = "adeeba";
        Map<Character, Integer> hm = new LinkedHashMap<>();
        // Count each character in the string and store it in the hashmap
        for (char c : s.toCharArray()) {
            hm.put(c, hm.getOrDefault(c, 0) + 1);
            hm.putIfAbsent(c, 0); // Ensure the character is added to the map even if its count is zero
        }
        // Print the characters and their counts in the order they appeared in the

        for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
            System.out.print(entry.getKey() + "-" + entry.getValue() + " ");
        }
        // Output: a-2 d-1 e-2 b-1

    }

}

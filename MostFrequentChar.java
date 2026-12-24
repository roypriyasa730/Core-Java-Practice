import java.util.LinkedHashMap;
import java.util.Map;

//Input: "success" → Output: s-3 
public class MostFrequentChar {
    public static void main(String[] args) {
        String s = "success";
        Map<Character, Integer> hm = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            hm.merge(c, 1, Integer::sum);
        }
    }
}

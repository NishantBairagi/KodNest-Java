
import java.util.Map;
import java.util.TreeMap;

public class TreeMapEx {

    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(2, "ravi");
        map.put(1, "raja");
        map.put(3, "kamal");

        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}

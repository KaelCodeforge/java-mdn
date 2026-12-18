import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class HashMapClassJob047 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        HashMap<String, Integer> scores = new HashMap<String, Integer>();
        System.out.println("新建: " + scores);
        scores.put("alice", 90);
        scores.put("bob", 85);
        scorePut(scores, "alice", 95);
        System.out.println("alice -> " + scores.get("alice"));
        System.out.println("size -> " + scores.size());
        System.out.println("containsKey(carol) -> " + scores.containsKey("carol"));
        scores.remove("bob");
        System.out.println("remove(bob) 后 size -> " + scores.size());

        section("class-null-and-views");
        HashMap<String, String> map = new HashMap<String, String>();
        map.put(null, "null-key-value");
        map.put("k", null);
        System.out.println("get(null) -> " + map.get(null));
        System.out.println("containsKey(k) -> " + map.containsKey("k"));
        System.out.println("containsValue(null) -> " + map.containsValue(null));
        System.out.println("getOrDefault(k, 默认) -> " + map.getOrDefault("k", "默认"));
        List<String> keys = new ArrayList<String>(map.keySet());
        System.out.println("keySet 包含 null 键 -> " + keys.contains(null));
        Map<String, Integer> counts = new HashMap<String, Integer>();
        String[] words = {"a", "b", "a", "c", "a"};
        for (String w : words) {
            counts.merge(w, 1, Integer::sum);
        }
        System.out.println("merge 统计次数 -> " + new TreeMap<String, Integer>(counts));
        String[] grouped = {"x", "y", "x"};
        Map<String, List<String>> multi = new HashMap<String, List<String>>();
        for (String g : grouped) {
            multi.computeIfAbsent(g, k -> new ArrayList<String>()).add(g);
        }
        System.out.println("computeIfAbsent 分组 x 的数量 -> " + multi.get("x").size());
    }

    static void scorePut(HashMap<String, Integer> map, String key, int value) {
        Integer previous = map.put(key, value);
        System.out.println("put(" + key + ", " + value + ") 旧值 -> " + previous);
    }
}

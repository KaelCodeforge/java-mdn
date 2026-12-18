import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/** SortedMap 接口的常用方法：排序、范围视图、首尾键与集合视图 */
public class SortedMapJob077 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        SortedMap<String, Integer> overview = new TreeMap<>();
        overview.put("carol", 80);
        overview.put("alice", 95);
        overview.put("bob", 70);
        System.out.println("按 key 自然排序 -> " + overview);
        System.out.println("firstKey / lastKey -> " + overview.firstKey() + " / " + overview.lastKey());

        section("comparator-natural");
        SortedMap<String, Integer> natural = new TreeMap<>();
        System.out.println("自然顺序的 comparator() -> " + natural.comparator());
        natural.put("b", 2);
        natural.put("a", 1);
        System.out.println("自然顺序遍历 -> " + natural.keySet());

        section("comparator-custom");
        Comparator<String> desc = Comparator.reverseOrder();
        SortedMap<String, Integer> byDesc = new TreeMap<>(desc);
        byDesc.put("b", 2);
        byDesc.put("a", 1);
        byDesc.put("c", 3);
        System.out.println("comparator() 就是创建时传入的那个 -> " + (byDesc.comparator() == desc));
        System.out.println("逆序遍历 -> " + byDesc.keySet());

        section("entrySet-order");
        SortedMap<String, Integer> entryScores = new TreeMap<>();
        entryScores.put("carol", 80);
        entryScores.put("alice", 95);
        entryScores.put("bob", 70);
        StringBuilder order = new StringBuilder();
        for (Map.Entry<String, Integer> e : entryScores.entrySet()) {
            if (order.length() > 0) order.append(", ");
            order.append(e.getKey()).append("=").append(e.getValue());
        }
        System.out.println("entrySet 按 key 升序 -> " + order);
        System.out.println("entrySet().size() -> " + entryScores.entrySet().size());

        section("entrySet-backed");
        SortedMap<String, Integer> entryBacked = new TreeMap<>();
        entryBacked.put("a", 1);
        entryBacked.put("b", 2);
        Set<Map.Entry<String, Integer>> entryView = entryBacked.entrySet();
        entryView.iterator().next().setValue(10);
        System.out.println("通过 entrySet 改值反映回 map -> " + entryBacked);
        entryBacked.put("c", 3);
        System.out.println("map 的改动反映到 entrySet -> " + entryView);

        section("firstKey-basic");
        SortedMap<String, Integer> firstScores = new TreeMap<>();
        firstScores.put("carol", 80);
        firstScores.put("alice", 95);
        firstScores.put("bob", 70);
        System.out.println("firstKey() -> " + firstScores.firstKey());

        section("firstKey-empty");
        SortedMap<String, Integer> firstEmpty = new TreeMap<>();
        try {
            firstEmpty.firstKey();
        } catch (NoSuchElementException e) {
            System.out.println("空 map 的 firstKey() 抛 -> " + e.getClass().getSimpleName());
        }

        section("headMap-basic");
        SortedMap<String, Integer> headScores = new TreeMap<>();
        headScores.put("carol", 80);
        headScores.put("alice", 95);
        headScores.put("bob", 70);
        headScores.put("dave", 60);
        System.out.println("headMap(\"carol\") -> " + headScores.headMap("carol"));
        System.out.println("不含上界 carol -> " + headScores.headMap("carol").containsKey("carol"));

        section("headMap-backed");
        SortedMap<String, Integer> headSource = new TreeMap<>();
        headSource.put("alice", 95);
        headSource.put("bob", 70);
        headSource.put("carol", 80);
        SortedMap<String, Integer> head = headSource.headMap("carol");
        head.put("bob", 75);
        System.out.println("改视图反映回原 map -> " + headSource);
        headSource.put("aaron", 50);
        System.out.println("改原 map 反映到视图 -> " + head);
        try {
            head.put("dave", 60);
        } catch (IllegalArgumentException e) {
            System.out.println("向视图插入范围外的 key 抛 -> " + e.getClass().getSimpleName());
        }

        section("keySet-order");
        SortedMap<String, Integer> keyScores = new TreeMap<>();
        keyScores.put("carol", 80);
        keyScores.put("alice", 95);
        keyScores.put("bob", 70);
        System.out.println("keySet()（升序）-> " + keyScores.keySet());

        section("keySet-remove");
        SortedMap<String, Integer> keyBacked = new TreeMap<>();
        keyBacked.put("alice", 95);
        keyBacked.put("bob", 70);
        keyBacked.put("carol", 80);
        Set<String> keys = keyBacked.keySet();
        keys.remove("bob");
        System.out.println("keySet().remove 后 -> " + keyBacked);
        try {
            keys.add("dave");
        } catch (UnsupportedOperationException e) {
            System.out.println("keySet() 不支持 add -> " + e.getClass().getSimpleName());
        }

        section("lastKey-basic");
        SortedMap<String, Integer> lastScores = new TreeMap<>();
        lastScores.put("carol", 80);
        lastScores.put("alice", 95);
        lastScores.put("bob", 70);
        System.out.println("lastKey() -> " + lastScores.lastKey());

        section("lastKey-empty");
        SortedMap<String, Integer> lastEmpty = new TreeMap<>();
        try {
            lastEmpty.lastKey();
        } catch (NoSuchElementException e) {
            System.out.println("空 map 的 lastKey() 抛 -> " + e.getClass().getSimpleName());
        }

        section("subMap-basic");
        SortedMap<String, Integer> subScores = new TreeMap<>();
        subScores.put("alice", 95);
        subScores.put("bob", 70);
        subScores.put("carol", 80);
        subScores.put("dave", 60);
        System.out.println("subMap(\"bob\", \"dave\") -> " + subScores.subMap("bob", "dave"));
        System.out.println("两端相等得到空视图 -> " + subScores.subMap("bob", "bob"));

        section("subMap-exception");
        SortedMap<String, Integer> subSource = new TreeMap<>();
        subSource.put("alice", 95);
        subSource.put("bob", 70);
        try {
            subSource.subMap("carol", "alice");
        } catch (IllegalArgumentException e) {
            System.out.println("fromKey > toKey 抛 -> " + e.getClass().getSimpleName());
        }
        SortedMap<String, Integer> sub = subSource.subMap("bob", "carol");
        try {
            sub.put("dave", 60);
        } catch (IllegalArgumentException e) {
            System.out.println("插入范围外的 key 抛 -> " + e.getClass().getSimpleName());
        }

        section("tailMap-basic");
        SortedMap<String, Integer> tailScores = new TreeMap<>();
        tailScores.put("alice", 95);
        tailScores.put("bob", 70);
        tailScores.put("carol", 80);
        System.out.println("tailMap(\"bob\") -> " + tailScores.tailMap("bob"));
        System.out.println("包含下界 bob -> " + tailScores.tailMap("bob").containsKey("bob"));

        section("values-order");
        SortedMap<String, Integer> valScores = new TreeMap<>();
        valScores.put("carol", 80);
        valScores.put("alice", 95);
        valScores.put("bob", 70);
        System.out.println("values() 按 key 升序 -> " + valScores.values());

        section("values-remove");
        SortedMap<String, Integer> valBacked = new TreeMap<>();
        valBacked.put("bob", 70);
        valBacked.put("carol", 80);
        valBacked.put("alice", 95);
        System.out.println("values().remove(70) -> " + valBacked.values().remove(70));
        System.out.println("原 map 变为 -> " + valBacked);
        try {
            valBacked.values().add(100);
        } catch (UnsupportedOperationException e) {
            System.out.println("values() 不支持 add -> " + e.getClass().getSimpleName());
        }
    }
}

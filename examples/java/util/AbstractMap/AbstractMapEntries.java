import java.util.AbstractMap;
import java.util.AbstractMap.SimpleEntry;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.LinkedHashMap;
import java.util.Map;

/** AbstractMap.SimpleEntry 与 AbstractMap.SimpleImmutableEntry 的用法对照。 */
public class AbstractMapEntries {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("SimpleEntry-basic");
        SimpleEntry<String, Integer> entry = new SimpleEntry<String, Integer>("a", 1);
        System.out.println("key=" + entry.getKey() + "，value=" + entry.getValue());
        System.out.println("setValue 返回旧值: " + entry.setValue(2) + "，新值: " + entry.getValue());
        System.out.println("toString: " + entry);

        section("SimpleEntry-copy-and-compare");
        Map<String, Integer> map = new LinkedHashMap<String, Integer>();
        map.put("x", 10);
        Map.Entry<String, Integer> original = map.entrySet().iterator().next();
        SimpleEntry<String, Integer> copied = new SimpleEntry<String, Integer>(original);
        System.out.println("复制构造: " + copied + "，与原始条目 equals: " + copied.equals(original));
        SimpleEntry<String, Integer> same = new SimpleEntry<String, Integer>("x", 10);
        System.out.println("equals: " + copied.equals(same) + "，hashCode 相同: " + (copied.hashCode() == same.hashCode()));
        System.out.println("hashCode 公式: " + ("x".hashCode() ^ Integer.valueOf(10).hashCode()));
        SimpleEntry<String, Integer> nulls = new SimpleEntry<String, Integer>(null, null);
        System.out.println("null 键值 hashCode: " + nulls.hashCode() + "，toString: " + nulls);
        System.out.println("与非 Entry 比较: " + copied.equals("x=10"));

        section("SimpleImmutableEntry-basic");
        SimpleImmutableEntry<String, Integer> immutable = new SimpleImmutableEntry<String, Integer>("a", 1);
        System.out.println("key=" + immutable.getKey() + "，value=" + immutable.getValue() + "，toString: " + immutable);
        try {
            immutable.setValue(2);
        } catch (UnsupportedOperationException e) {
            System.out.println("setValue 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        System.out.println("值保持不变: " + immutable.getValue());

        section("SimpleImmutableEntry-copy-and-compare");
        SimpleImmutableEntry<String, Integer> snapshot = new SimpleImmutableEntry<String, Integer>(
                new SimpleEntry<String, Integer>("x", 10));
        System.out.println("复制构造: " + snapshot);
        System.out.println("与可变条目 equals: " + snapshot.equals(new SimpleEntry<String, Integer>("x", 10)));
        System.out.println("hashCode: " + snapshot.hashCode());
        SimpleImmutableEntry<String, Integer> sameImmutable = new SimpleImmutableEntry<String, Integer>("x", 10);
        System.out.println("不可变条目之间 equals: " + snapshot.equals(sameImmutable) + "，hashCode 相同: " + (snapshot.hashCode() == sameImmutable.hashCode()));
        System.out.println("与非 Entry 比较: " + snapshot.equals(map));
    }
}

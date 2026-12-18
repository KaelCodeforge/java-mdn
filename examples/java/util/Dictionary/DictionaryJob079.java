import java.util.Collections;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

/** Dictionary 抽象契约示例：用 LinkedHashMap 实现一个最小的键值字典 */
public class DictionaryJob079 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 最小实现：保留插入顺序，并按键值均非 null 的契约做检查 */
    static class MiniDictionary<K, V> extends Dictionary<K, V> {
        private final Map<K, V> map = new LinkedHashMap<K, V>();

        @Override
        public int size() {
            return map.size();
        }

        @Override
        public boolean isEmpty() {
            return map.isEmpty();
        }

        @Override
        public Enumeration<K> keys() {
            return Collections.enumeration(map.keySet());
        }

        @Override
        public Enumeration<V> elements() {
            return Collections.enumeration(map.values());
        }

        @Override
        public V get(Object key) {
            if (key == null) {
                throw new NullPointerException();
            }
            return map.get(key);
        }

        @Override
        public V put(K key, V value) {
            if (key == null || value == null) {
                throw new NullPointerException();
            }
            return map.put(key, value);
        }

        @Override
        public V remove(Object key) {
            if (key == null) {
                throw new NullPointerException();
            }
            return map.remove(key);
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        Dictionary<String, String> overview = new MiniDictionary<String, String>();
        overview.put("cn", "中国");
        System.out.println("size -> " + overview.size());
        System.out.println("get(\"cn\") -> " + overview.get("cn"));
        System.out.println("keys 的第一个键 -> " + overview.keys().nextElement());

        section("Dictionary-constructor");
        Dictionary<String, Integer> fresh = new MiniDictionary<String, Integer>();
        System.out.println("构造子类实例: " + fresh.getClass().getSimpleName());
        System.out.println("刚构造时为空: " + fresh.isEmpty() + "，大小 " + fresh.size());

        section("elements-values");
        Dictionary<String, Integer> withValues = new MiniDictionary<String, Integer>();
        withValues.put("one", 1);
        withValues.put("two", 2);
        withValues.put("three", 3);
        Enumeration<Integer> values = withValues.elements();
        while (values.hasMoreElements()) {
            System.out.println("value -> " + values.nextElement());
        }

        section("get-found-missing");
        Dictionary<String, String> withGet = new MiniDictionary<String, String>();
        withGet.put("cn", "中国");
        System.out.println("get(\"cn\") -> " + withGet.get("cn"));
        System.out.println("get(\"jp\") -> " + withGet.get("jp"));
        try {
            withGet.get(null);
        } catch (NullPointerException e) {
            System.out.println("get(null) -> " + e.getClass().getSimpleName());
        }

        section("isEmpty-empty-nonempty");
        Dictionary<String, Integer> withEmpty = new MiniDictionary<String, Integer>();
        System.out.println("空: " + withEmpty.isEmpty());
        withEmpty.put("a", 1);
        System.out.println("放一条后: " + withEmpty.isEmpty());
        withEmpty.remove("a");
        System.out.println("删掉后: " + withEmpty.isEmpty());

        section("keys-all-keys");
        Dictionary<String, Integer> withKeys = new MiniDictionary<String, Integer>();
        withKeys.put("one", 1);
        withKeys.put("two", 2);
        withKeys.put("three", 3);
        Enumeration<String> keys = withKeys.keys();
        while (keys.hasMoreElements()) {
            System.out.println("key -> " + keys.nextElement());
        }

        section("put-insert-replace");
        Dictionary<String, Integer> withPut = new MiniDictionary<String, Integer>();
        System.out.println("首次 put 返回 -> " + withPut.put("a", 1));
        System.out.println("覆盖 put 返回旧值 -> " + withPut.put("a", 2));
        System.out.println("get(\"a\") -> " + withPut.get("a"));
        System.out.println("新键 put 返回 -> " + withPut.put("bb", 3));
        System.out.println("put 后大小 -> " + withPut.size());
        try {
            withPut.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            withPut.put("x", null);
        } catch (NullPointerException e) {
            System.out.println("null 值 -> " + e.getClass().getSimpleName());
        }

        section("remove-existing-missing");
        Dictionary<String, String> withRemove = new MiniDictionary<String, String>();
        withRemove.put("a", "apple");
        System.out.println("remove(\"a\") 返回 -> " + withRemove.remove("a"));
        System.out.println("删除后 get -> " + withRemove.get("a"));
        System.out.println("remove 不存在的键 -> " + withRemove.remove("missing"));
        System.out.println("删除后大小 -> " + withRemove.size());
        try {
            withRemove.remove(null);
        } catch (NullPointerException e) {
            System.out.println("remove(null) -> " + e.getClass().getSimpleName());
        }

        section("size-count");
        Dictionary<String, Integer> withSize = new MiniDictionary<String, Integer>();
        System.out.println("初始大小 -> " + withSize.size());
        withSize.put("a", 1);
        withSize.put("b", 2);
        withSize.put("a", 3);
        System.out.println("3 次 put（其中 1 次覆盖同名键）后大小 -> " + withSize.size());
    }
}

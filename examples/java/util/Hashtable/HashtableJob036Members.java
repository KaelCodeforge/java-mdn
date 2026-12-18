import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public class HashtableJob036Members {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-default");
        Hashtable<String, Integer> empty = new Hashtable<String, Integer>();
        System.out.println("new Hashtable<>() size -> " + empty.size());
        System.out.println("isEmpty() -> " + empty.isEmpty());

        section("constructors-capacity");
        Hashtable<String, Integer> sized = new Hashtable<String, Integer>(32);
        sized.put("one", 1);
        System.out.println("new Hashtable<>(32).size() -> " + sized.size());
        System.out.println("get(\"one\") -> " + sized.get("one"));

        section("constructors-capacity-load");
        Hashtable<String, Integer> load = new Hashtable<String, Integer>(16, 0.5f);
        load.put("two", 2);
        System.out.println("new Hashtable<>(16, 0.5f).get(\"two\") -> " + load.get("two"));

        section("constructors-map");
        Map<String, Integer> source = new HashMap<String, Integer>();
        source.put("a", 1);
        source.put("b", 2);
        Hashtable<String, Integer> copied = new Hashtable<String, Integer>(source);
        System.out.println("由 Map 构造后 size() -> " + copied.size());
        System.out.println("get(\"a\") -> " + copied.get("a"));
        source.put("c", 3);
        System.out.println("修改原 Map 后 copied.size() -> " + copied.size());

        section("constructors-invalid");
        try {
            new Hashtable<String, Integer>(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("initialCapacity = -1 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            new Hashtable<String, Integer>(10, 0f);
        } catch (IllegalArgumentException ex) {
            System.out.println("loadFactor = 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
        }
        try {
            new Hashtable<String, Integer>((Map<String, Integer>) null);
        } catch (NullPointerException ex) {
            System.out.println("map = null -> " + ex.getClass().getName());
        }

        section("clear-basic");
        Hashtable<String, Integer> table = new Hashtable<String, Integer>();
        table.put("a", 1);
        table.put("b", 2);
        System.out.println("clear 前 size() -> " + table.size());
        table.clear();
        System.out.println("clear 后 size() -> " + table.size());
        System.out.println("clear 后 isEmpty() -> " + table.isEmpty());
        table.put("c", 3);
        System.out.println("clear 之后还能继续 put，size() -> " + table.size());

        section("clone-basic");
        Hashtable<String, Integer> original = new Hashtable<String, Integer>();
        original.put("a", 1);
        original.put("b", 2);
        @SuppressWarnings("unchecked")
        Hashtable<String, Integer> copy = (Hashtable<String, Integer>) original.clone();
        System.out.println("copy.equals(original) -> " + copy.equals(original));
        System.out.println("copy 与 original 是不同对象 -> " + (copy != original));
        copy.put("c", 3);
        System.out.println("copy 新增键后 original.size() -> " + original.size());
        System.out.println("copy.size() -> " + copy.size());

        section("clone-shallow");
        Hashtable<String, StringBuilder> shallow = new Hashtable<String, StringBuilder>();
        shallow.put("a", new StringBuilder("hello"));
        @SuppressWarnings("unchecked")
        Hashtable<String, StringBuilder> shallowCopy = (Hashtable<String, StringBuilder>) shallow.clone();
        System.out.println("值是同一对象（浅拷贝） -> " + (shallow.get("a") == shallowCopy.get("a")));
        shallowCopy.get("a").append("!");
        System.out.println("修改共享值后原表也看到变化 -> " + shallow.get("a"));

        section("compute-insert");
        Hashtable<String, Integer> counts = new Hashtable<String, Integer>();
        Integer first = counts.compute("apple", (k, v) -> (v == null) ? 1 : v + 1);
        System.out.println("不存在时 compute 返回 -> " + first);
        System.out.println("计算后 get(\"apple\") -> " + counts.get("apple"));

        section("compute-update");
        Hashtable<String, Integer> counts2 = new Hashtable<String, Integer>();
        counts2.put("apple", 2);
        Integer updated = counts2.compute("apple", (k, v) -> v + 10);
        System.out.println("已存在时 compute 返回 -> " + updated);
        System.out.println("计算时拿到的旧值 -> " + (updated == 12));

        section("compute-remove");
        Hashtable<String, Integer> counts3 = new Hashtable<String, Integer>();
        counts3.put("apple", 5);
        Integer removed = counts3.compute("apple", (k, v) -> null);
        System.out.println("函数返回 null 时返回值 -> " + removed);
        System.out.println("此后 containsKey(\"apple\") -> " + counts3.containsKey("apple"));

        section("compute-errors");
        Hashtable<String, Integer> table2 = new Hashtable<String, Integer>();
        try {
            table2.compute("a", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getName());
        }
        try {
            table2.compute(null, (k, v) -> 1);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getName());
        }

        section("computeIfAbsent-present");
        final int[] calls = {0};
        Hashtable<String, Integer> table3 = new Hashtable<String, Integer>();
        table3.put("a", 7);
        Integer existing = table3.computeIfAbsent("a", k -> {
            calls[0]++;
            return 99;
        });
        System.out.println("键已存在时返回 -> " + existing);
        System.out.println("函数被调用次数 -> " + calls[0]);
        System.out.println("表里仍是原值 -> " + table3.get("a"));

        section("computeIfAbsent-missing");
        Hashtable<String, Integer> table4 = new Hashtable<String, Integer>();
        Integer computed = table4.computeIfAbsent("x", k -> k.length() * 10);
        System.out.println("键不存在时计算并返回 -> " + computed);
        System.out.println("新值已写入 -> " + table4.get("x"));
        Integer second = table4.computeIfAbsent("x", k -> 999);
        System.out.println("再次调用直接返回旧值 -> " + second);

        section("computeIfAbsent-null-result");
        Hashtable<String, StringBuilder> table5 = new Hashtable<String, StringBuilder>();
        StringBuilder result = table5.computeIfAbsent("k", k -> null);
        System.out.println("函数返回 null 时返回 -> " + result);
        System.out.println("没有记录映射 -> " + (table5.containsKey("k") == false));
        table5.computeIfAbsent("k", k -> new StringBuilder());
        System.out.println("多值场景：同一列表累加 -> "
                + table5.computeIfAbsent("k", k -> new StringBuilder()).append("v1").append(",").append("v2"));

        section("computeIfAbsent-errors");
        Hashtable<String, String> table6 = new Hashtable<String, String>();
        try {
            table6.computeIfAbsent("a", null);
        } catch (NullPointerException ex) {
            System.out.println("mappingFunction 为 null -> " + ex.getClass().getName());
        }
        try {
            table6.computeIfAbsent(null, k -> "v");
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getName());
        }

        section("computeIfPresent-absent");
        final int[] calls2 = {0};
        Hashtable<String, Integer> table7 = new Hashtable<String, Integer>();
        Integer none = table7.computeIfPresent("missing", (k, v) -> {
            calls2[0]++;
            return v + 1;
        });
        System.out.println("键不存在时返回 -> " + none);
        System.out.println("函数被调用次数 -> " + calls2[0]);

        section("computeIfPresent-update");
        Hashtable<String, Integer> table8 = new Hashtable<String, Integer>();
        table8.put("a", 3);
        Integer newValue = table8.computeIfPresent("a", (k, v) -> v * v);
        System.out.println("计算后的新值 -> " + newValue);
        System.out.println("表中新值 -> " + table8.get("a"));

        section("computeIfPresent-remove");
        Hashtable<String, Integer> table9 = new Hashtable<String, Integer>();
        table9.put("a", 3);
        Integer removed2 = table9.computeIfPresent("a", (k, v) -> null);
        System.out.println("函数返回 null 时返回 -> " + removed2);
        System.out.println("映射被移除 -> " + (table9.containsKey("a") == false));

        section("computeIfPresent-errors");
        Hashtable<String, String> table10 = new Hashtable<String, String>();
        try {
            table10.computeIfPresent("a", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getName());
        }

        section("contains-basic");
        Hashtable<String, String> table11 = new Hashtable<String, String>();
        table11.put("a", "one");
        table11.put("b", "one");
        table11.put("c", "two");
        System.out.println("contains(\"one\") -> " + table11.contains("one"));
        System.out.println("contains(\"three\") -> " + table11.contains("three"));
        System.out.println("contains(new String(\"two\")) -> " + table11.contains(new String("two")));

        section("contains-null");
        Hashtable<String, String> table12 = new Hashtable<String, String>();
        try {
            table12.contains(null);
        } catch (NullPointerException ex) {
            System.out.println("contains(null) -> " + ex.getClass().getName());
        }

        section("containsKey-basic");
        Hashtable<String, Integer> table13 = new Hashtable<String, Integer>();
        table13.put("a", 1);
        System.out.println("containsKey(\"a\") -> " + table13.containsKey("a"));
        System.out.println("containsKey(\"b\") -> " + table13.containsKey("b"));
        System.out.println("containsKey(new String(\"a\")) -> " + table13.containsKey(new String("a")));
        try {
            table13.containsKey(null);
        } catch (NullPointerException ex) {
            System.out.println("containsKey(null) -> " + ex.getClass().getName());
        }

        section("containsValue-basic");
        Hashtable<String, Integer> table14 = new Hashtable<String, Integer>();
        table14.put("a", 1);
        table14.put("b", 1);
        table14.put("c", 2);
        System.out.println("containsValue(2) -> " + table14.containsValue(2));
        System.out.println("containsValue(3) -> " + table14.containsValue(3));
        try {
            table14.containsValue(null);
        } catch (NullPointerException ex) {
            System.out.println("containsValue(null) -> " + ex.getClass().getName());
        }

        section("elements-basic");
        Hashtable<String, Integer> table15 = new Hashtable<String, Integer>();
        table15.put("a", 10);
        table15.put("b", 20);
        table15.put("c", 30);
        Enumeration<Integer> values = table15.elements();
        int sum = 0;
        int count = 0;
        while (values.hasMoreElements()) {
            sum += values.nextElement();
            count++;
        }
        System.out.println("元素个数 -> " + count);
        System.out.println("元素之和 -> " + sum);

        section("entrySet-view");
        Hashtable<String, Integer> table16 = new Hashtable<String, Integer>();
        table16.put("b", 2);
        table16.put("a", 1);
        TreeMap<String, Integer> sorted = new TreeMap<String, Integer>();
        for (Map.Entry<String, Integer> e : table16.entrySet()) {
            sorted.put(e.getKey(), e.getValue());
        }
        System.out.println("entrySet 排序后 -> " + sorted);
        table16.put("c", 3);
        System.out.println("对 map 新增后 entrySet.size() 同步变为 -> " + table16.entrySet().size());

        section("entrySet-modify");
        Hashtable<String, Integer> table17 = new Hashtable<String, Integer>();
        table17.put("a", 1);
        table17.put("b", 2);
        for (Map.Entry<String, Integer> e : table17.entrySet()) {
            if (e.getKey().equals("a")) {
                e.setValue(100);
            }
        }
        System.out.println("entrySet 里 setValue 后 table.get(\"a\") -> " + table17.get("a"));
        table17.entrySet().remove(new java.util.AbstractMap.SimpleEntry<String, Integer>("b", 2));
        System.out.println("从 entrySet 删除后 containsKey(\"b\") -> " + table17.containsKey("b"));

        section("equals-basic");
        Hashtable<String, Integer> e1 = new Hashtable<String, Integer>();
        e1.put("a", 1);
        e1.put("b", 2);
        Hashtable<String, Integer> e2 = new Hashtable<String, Integer>();
        e2.put("b", 2);
        e2.put("a", 1);
        Map<String, Integer> e3 = new HashMap<String, Integer>();
        e3.put("a", 1);
        e3.put("b", 2);
        System.out.println("映射相同 -> " + e1.equals(e2));
        System.out.println("和 HashMap 映射相同 -> " + e1.equals(e3));
        e2.put("c", 3);
        System.out.println("多一个映射 -> " + e1.equals(e2));
        System.out.println("和非 Map 比较 -> " + e1.equals("a=1"));

        section("forEach-basic");
        Hashtable<String, Integer> table18 = new Hashtable<String, Integer>();
        table18.put("a", 1);
        table18.put("b", 2);
        table18.put("c", 3);
        final int[] total = {0};
        table18.forEach((k, v) -> total[0] += v);
        System.out.println("forEach 求和 -> " + total[0]);
        final List<String> seen = new ArrayList<String>();
        table18.forEach((k, v) -> seen.add(k + "=" + v));
        Collections.sort(seen);
        System.out.println("forEach 排序后的遍历结果 -> " + seen);
        try {
            table18.forEach(null);
        } catch (NullPointerException ex) {
            System.out.println("action 为 null -> " + ex.getClass().getName());
        }

        section("get-basic");
        Hashtable<String, String> table19 = new Hashtable<String, String>();
        table19.put("a", "apple");
        System.out.println("get(\"a\") -> " + table19.get("a"));
        System.out.println("get(\"missing\") -> " + table19.get("missing"));
        try {
            table19.get(null);
        } catch (NullPointerException ex) {
            System.out.println("get(null) -> " + ex.getClass().getName());
        }

        section("getOrDefault-basic");
        Hashtable<String, Integer> table20 = new Hashtable<String, Integer>();
        table20.put("a", 1);
        System.out.println("键存在 -> " + table20.getOrDefault("a", 0));
        System.out.println("键不存在 -> " + table20.getOrDefault("missing", 0));
        System.out.println("defaultValue 为 null -> " + table20.getOrDefault("missing", null));
        try {
            table20.getOrDefault(null, 0);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getName());
        }

        section("hashCode-basic");
        Hashtable<String, Integer> table21 = new Hashtable<String, Integer>();
        table21.put("a", 1);
        table21.put("b", 2);
        int manual = 0;
        for (Map.Entry<String, Integer> e : table21.entrySet()) {
            manual += e.getKey().hashCode() ^ e.getValue().hashCode();
        }
        System.out.println("hashCode() 等于各 entry hashCode 之和 -> " + (table21.hashCode() == manual));
        Hashtable<String, Integer> table21b = new Hashtable<String, Integer>();
        table21b.put("b", 2);
        table21b.put("a", 1);
        System.out.println("映射相同则 hashCode 相同 -> " + (table21.hashCode() == table21b.hashCode()));
        System.out.println("空表的 hashCode() -> " + new Hashtable<String, Integer>().hashCode());

        section("isEmpty-basic");
        Hashtable<String, Integer> table22 = new Hashtable<String, Integer>();
        System.out.println("新建后 isEmpty() -> " + table22.isEmpty());
        table22.put("a", 1);
        System.out.println("put 后 isEmpty() -> " + table22.isEmpty());
        table22.clear();
        System.out.println("clear 后 isEmpty() -> " + table22.isEmpty());

        section("keySet-basic");
        Hashtable<String, Integer> table23 = new Hashtable<String, Integer>();
        table23.put("b", 2);
        table23.put("a", 1);
        System.out.println("排序后的 keySet -> " + new TreeSet<String>(table23.keySet()));
        System.out.println("keySet().contains(\"a\") -> " + table23.keySet().contains("a"));
        table23.keySet().remove("a");
        System.out.println("经 keySet 删除后 table.containsKey(\"a\") -> " + table23.containsKey("a"));

        section("keys-basic");
        Hashtable<String, Integer> table24 = new Hashtable<String, Integer>();
        table24.put("a", 1);
        table24.put("b", 2);
        table24.put("c", 3);
        Enumeration<String> keys = table24.keys();
        TreeSet<String> collected = new TreeSet<String>();
        while (keys.hasMoreElements()) {
            collected.add(keys.nextElement());
        }
        System.out.println("keys() 遍历排序后 -> " + collected);

        section("merge-absent");
        Hashtable<String, String> table25 = new Hashtable<String, String>();
        String merged = table25.merge("k", "v", (oldVal, newVal) -> oldVal + newVal);
        System.out.println("键不存在时返回 -> " + merged);
        System.out.println("直接写入 -> " + table25.get("k"));

        section("merge-present");
        Hashtable<String, String> table26 = new Hashtable<String, String>();
        table26.put("k", "hello");
        String joined = table26.merge("k", " world", String::concat);
        System.out.println("已存在时合并结果 -> " + joined);
        System.out.println("表里新值 -> " + table26.get("k"));
        System.out.println("多个字符合并 -> "
                + table26.merge("k", "!", (oldVal, newVal) -> oldVal + newVal + newVal));

        section("merge-remove");
        Hashtable<String, Integer> table27 = new Hashtable<String, Integer>();
        table27.put("a", 1);
        Integer removedVal = table27.merge("a", 5, (oldVal, newVal) -> null);
        System.out.println("函数返回 null 时返回 -> " + removedVal);
        System.out.println("映射被移除 -> " + (table27.containsKey("a") == false));

        section("merge-errors");
        Hashtable<String, String> table28 = new Hashtable<String, String>();
        try {
            table28.merge("k", "v", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getName());
        }
        try {
            table28.merge(null, "v", (a, b) -> a);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getName());
        }

        section("put-basic");
        Hashtable<String, Integer> table29 = new Hashtable<String, Integer>();
        Integer prev1 = table29.put("a", 1);
        System.out.println("首次 put 返回值 -> " + prev1);
        Integer prev2 = table29.put("a", 2);
        System.out.println("覆盖时返回旧值 -> " + prev2);
        System.out.println("表里新值 -> " + table29.get("a"));

        section("put-null");
        Hashtable<String, Integer> table30 = new Hashtable<String, Integer>();
        try {
            table30.put("a", null);
        } catch (NullPointerException ex) {
            System.out.println("value 为 null -> " + ex.getClass().getName());
        }
        try {
            table30.put(null, 1);
        } catch (NullPointerException ex) {
            System.out.println("key 为 null -> " + ex.getClass().getName());
        }

        section("putAll-basic");
        Hashtable<String, Integer> target = new Hashtable<String, Integer>();
        target.put("a", 1);
        Map<String, Integer> more = new HashMap<String, Integer>();
        more.put("a", 100);
        more.put("b", 2);
        target.putAll(more);
        System.out.println("putAll 后排序输出 -> " + new TreeMap<String, Integer>(target));
        try {
            target.putAll(null);
        } catch (NullPointerException ex) {
            System.out.println("map 为 null -> " + ex.getClass().getName());
        }
    }
}

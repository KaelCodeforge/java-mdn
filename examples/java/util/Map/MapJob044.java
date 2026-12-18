import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/** Map 接口的常用方法示例 */
public class MapJob044 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        Map<String, Integer> overview = new HashMap<>();
        overview.put("apple", 3);
        overview.put("banana", 5);
        overview.put("cherry", 2);
        System.out.println("size -> " + overview.size() + "，isEmpty -> " + overview.isEmpty());
        System.out.println("get(\"banana\") -> " + overview.get("banana"));
        System.out.println("keySet（排序后） -> " + new TreeSet<>(overview.keySet()));
        System.out.println("values（排序后） -> " + new TreeSet<>(overview.values()));
        Map<String, Integer> copy = new TreeMap<>(overview);
        System.out.println("HashMap 与 TreeMap 内容 equals -> " + overview.equals(copy));

        section("Entry-basic");
        Map<String, Integer> scores = new LinkedHashMap<>();
        scores.put("alice", 90);
        scores.put("bob", 80);
        StringBuilder listing = new StringBuilder();
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (listing.length() > 0) {
                listing.append(", ");
            }
            listing.append(entry.getKey()).append("=").append(entry.getValue());
        }
        System.out.println("entrySet -> " + listing);
        Map.Entry<String, Integer> first = scores.entrySet().iterator().next();
        System.out.println("setValue 返回旧值 -> " + first.setValue(95));
        System.out.println("写回 map -> " + scores.get("alice"));
        List<Map.Entry<String, Integer>> byValue = new ArrayList<>(scores.entrySet());
        byValue.sort(Map.Entry.comparingByValue());
        System.out.println("按值升序第一个 -> " + byValue.get(0).getKey());
        List<Map.Entry<String, Integer>> byKeyDesc = new ArrayList<>(scores.entrySet());
        byKeyDesc.sort(Map.Entry.comparingByKey(Collections.reverseOrder()));
        System.out.println("按键降序第一个 -> " + byKeyDesc.get(0).getKey());

        section("clear-basic");
        Map<String, Integer> cleared = new LinkedHashMap<>();
        cleared.put("a", 1);
        cleared.put("b", 2);
        System.out.println("clear 前 size -> " + cleared.size());
        cleared.clear();
        System.out.println("clear 后 size -> " + cleared.size() + "，isEmpty -> " + cleared.isEmpty());
        cleared.clear();
        System.out.println("对空 map 再 clear -> " + cleared.size());
        cleared.put("c", 3);
        System.out.println("clear 后仍可使用 -> " + cleared);

        section("clear-errors");
        Map<String, Integer> fixedClear = Collections.unmodifiableMap(new HashMap<String, Integer>());
        try {
            fixedClear.clear();
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map clear -> " + ex.getClass().getSimpleName());
        }

        section("compute-basic");
        Map<String, Integer> counts = new LinkedHashMap<>();
        counts.put("x", 3);
        System.out.println("compute 旧值 3 -> " + counts.compute("x", (k, v) -> v + 1));
        System.out.println("compute 后 map -> " + counts);
        System.out.println("compute 不存在的键 -> " + counts.compute("y", (k, v) -> v == null ? 10 : v + 1));
        System.out.println("加入 y 后 map -> " + counts);
        System.out.println("compute 返回 null 删除 -> " + counts.compute("x", (k, v) -> null));
        System.out.println("删除后 containsKey(\"x\") -> " + counts.containsKey("x"));
        System.out.println("对不存在的键返回 null -> " + counts.compute("z", (k, v) -> null) + "，仍不存在 -> " + !counts.containsKey("z"));

        section("compute-errors");
        Map<String, Integer> computeErr = new LinkedHashMap<>();
        computeErr.put("a", 1);
        try {
            computeErr.compute("a", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            computeErr.compute("a", (k, v) -> {
                throw new IllegalStateException("计算失败");
            });
        } catch (IllegalStateException ex) {
            System.out.println("函数抛异常 -> " + ex.getClass().getSimpleName() + "：" + ex.getMessage() + "，原值保留 -> " + computeErr.get("a"));
        }

        section("computeIfAbsent-basic");
        Map<String, List<String>> groups = new HashMap<>();
        groups.computeIfAbsent("fruit", k -> new ArrayList<>()).add("apple");
        groups.computeIfAbsent("fruit", k -> new ArrayList<>()).add("pear");
        groups.computeIfAbsent("veg", k -> new ArrayList<>()).add("carrot");
        System.out.println("多值 map fruit -> " + groups.get("fruit"));
        System.out.println("多值 map veg -> " + groups.get("veg"));
        Map<String, String> cache = new LinkedHashMap<>();
        cache.put("k1", "cached");
        final int[] calls = {0};
        String got = cache.computeIfAbsent("k1", k -> {
            calls[0]++;
            return "new";
        });
        System.out.println("已有映射不调用函数 -> " + got + "，调用次数 " + calls[0]);
        String computed = cache.computeIfAbsent("k2", k -> {
            calls[0]++;
            return "v-" + k;
        });
        System.out.println("缺失时计算 -> " + computed + "，调用次数 " + calls[0]);
        System.out.println("函数返回 null 不写入 -> " + cache.computeIfAbsent("k3", k -> null) + "，containsKey -> " + cache.containsKey("k3"));

        section("computeIfAbsent-errors");
        Map<String, String> ciaErr = new HashMap<>();
        try {
            ciaErr.computeIfAbsent("k", null);
        } catch (NullPointerException ex) {
            System.out.println("mappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        Map<String, String> ciaTree = new TreeMap<>();
        try {
            ciaTree.computeIfAbsent(null, k -> "v");
        } catch (NullPointerException ex) {
            System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
        }

        section("computeIfPresent-basic");
        Map<String, Integer> stock = new LinkedHashMap<>();
        stock.put("apple", 5);
        System.out.println("存在的键重算 -> " + stock.computeIfPresent("apple", (k, v) -> v + 3));
        System.out.println("重算后 -> " + stock);
        System.out.println("不存在的键 -> " + stock.computeIfPresent("pear", (k, v) -> 1) + "，仍不含 pear -> " + !stock.containsKey("pear"));
        System.out.println("函数返回 null 删除 -> " + stock.computeIfPresent("apple", (k, v) -> null));
        System.out.println("删除后 containsKey -> " + stock.containsKey("apple"));

        section("computeIfPresent-errors");
        Map<String, Integer> cipErr = new LinkedHashMap<>();
        cipErr.put("a", 1);
        try {
            cipErr.computeIfPresent("a", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            cipErr.computeIfPresent("a", (k, v) -> {
                throw new IllegalStateException("boom");
            });
        } catch (IllegalStateException ex) {
            System.out.println("函数抛异常 -> " + ex.getClass().getSimpleName() + "，原映射不变 -> " + cipErr.get("a"));
        }

        section("containsKey-basic");
        Map<String, String> dict = new HashMap<>();
        dict.put("apple", "苹果");
        dict.put("nullValue", null);
        System.out.println("containsKey(\"apple\") -> " + dict.containsKey("apple"));
        System.out.println("containsKey(\"pear\") -> " + dict.containsKey("pear"));
        System.out.println("键映射到 null 时 containsKey 仍为 true -> " + dict.containsKey("nullValue"));
        System.out.println("get 该键 -> " + dict.get("nullValue"));

        section("containsKey-errors");
        Map<String, String> ckTree = new TreeMap<>();
        ckTree.put("a", "1");
        try {
            ckTree.containsKey(null);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序 TreeMap 查 null 键 -> " + ex.getClass().getSimpleName());
        }

        section("containsValue-basic");
        Map<String, Integer> scoreValues = new HashMap<>();
        scoreValues.put("alice", 90);
        scoreValues.put("bob", 80);
        scoreValues.put("carol", 90);
        System.out.println("containsValue(90) -> " + scoreValues.containsValue(90));
        System.out.println("containsValue(100) -> " + scoreValues.containsValue(100));
        System.out.println("空 map containsValue(90) -> " + new HashMap<String, Integer>().containsValue(90));
        System.out.println("值为 null 的映射 -> " + containsValueNull());

        section("containsValue-errors");
        Map<String, Integer> cvTable = new Hashtable<>();
        cvTable.put("a", 1);
        try {
            cvTable.containsValue(null);
        } catch (NullPointerException ex) {
            System.out.println("不允许 null 值的 Hashtable containsValue(null) -> " + ex.getClass().getSimpleName());
        }

        section("entrySet-basic");
        Map<String, Integer> viewMap = new LinkedHashMap<>();
        viewMap.put("a", 1);
        viewMap.put("b", 2);
        Set<Map.Entry<String, Integer>> view = viewMap.entrySet();
        System.out.println("视图内容 -> " + view);
        viewMap.put("c", 3);
        System.out.println("改原 map 后视图同步 -> " + view);
        Iterator<Map.Entry<String, Integer>> it = view.iterator();
        while (it.hasNext()) {
            if (it.next().getKey().equals("b")) {
                it.remove();
            }
        }
        System.out.println("通过视图迭代器删除 b 后原 map -> " + viewMap);

        section("entrySet-errors");
        Map<String, Integer> esErr = new HashMap<>();
        esErr.put("a", 1);
        try {
            esErr.entrySet().add(new AbstractMap.SimpleEntry<>("b", 2));
        } catch (UnsupportedOperationException ex) {
            System.out.println("entrySet 视图不支持 add -> " + ex.getClass().getSimpleName());
        }

        section("equals-basic");
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("a", 1);
        hashMap.put("b", 2);
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("b", 2);
        treeMap.put("a", 1);
        System.out.println("不同实现、相同键值对 -> " + hashMap.equals(treeMap));
        System.out.println("顺序无关 -> " + new LinkedHashMap<>(treeMap).equals(hashMap));
        Map<String, Integer> diffValue = new HashMap<>(hashMap);
        diffValue.put("b", 3);
        System.out.println("值不同 -> " + hashMap.equals(diffValue));
        System.out.println("与非 Map 比较 -> " + hashMap.equals("not a map"));

        section("forEach-basic");
        Map<String, Integer> forEachMap = new LinkedHashMap<>();
        forEachMap.put("x", 1);
        forEachMap.put("y", 2);
        forEachMap.put("z", 3);
        StringBuilder visited = new StringBuilder();
        forEachMap.forEach((k, v) -> {
            if (visited.length() > 0) {
                visited.append(", ");
            }
            visited.append(k).append("=").append(v * 10);
        });
        System.out.println("forEach 后拼接 -> " + visited);
        final int[] sum = {0};
        forEachMap.forEach((k, v) -> sum[0] += v);
        System.out.println("累加值 -> " + sum[0]);

        section("forEach-errors");
        Map<String, Integer> feErr = new HashMap<>();
        feErr.put("a", 1);
        try {
            feErr.forEach(null);
        } catch (NullPointerException ex) {
            System.out.println("action 为 null -> " + ex.getClass().getSimpleName());
        }
        Map<String, Integer> modMap = new LinkedHashMap<>();
        modMap.put("a", 1);
        modMap.put("b", 2);
        modMap.put("c", 3);
        try {
            modMap.forEach((k, v) -> {
                if (k.equals("a")) {
                    modMap.remove("b");
                }
            });
        } catch (ConcurrentModificationException ex) {
            System.out.println("遍历中删除条目 -> " + ex.getClass().getSimpleName());
        }

        section("get-basic");
        Map<String, String> getMap = new HashMap<>();
        getMap.put("k", "v");
        getMap.put("nullable", null);
        System.out.println("get(\"k\") -> " + getMap.get("k"));
        System.out.println("get(\"missing\") -> " + getMap.get("missing"));
        System.out.println("键映射到 null 时 get -> " + getMap.get("nullable"));
        System.out.println("配合 containsKey 区分 -> " + getMap.containsKey("nullable"));

        section("get-errors");
        Map<String, String> getTree = new TreeMap<>();
        getTree.put("a", "1");
        try {
            getTree.get(null);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序 TreeMap get(null) -> " + ex.getClass().getSimpleName());
        }

        section("getOrDefault-basic");
        Map<String, Integer> defaults = new HashMap<>();
        defaults.put("a", 1);
        defaults.put("nullValue", null);
        System.out.println("存在键 -> " + defaults.getOrDefault("a", 99));
        System.out.println("不存在键 -> " + defaults.getOrDefault("missing", 99));
        System.out.println("键映射到 null 时仍返回 null，不回落默认值 -> " + defaults.getOrDefault("nullValue", 99));
        System.out.println("默认值为 null -> " + defaults.getOrDefault("missing", null));

        section("getOrDefault-errors");
        Map<String, Integer> godTree = new TreeMap<>();
        godTree.put("a", 1);
        try {
            godTree.getOrDefault(null, 99);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
        }

        section("hashCode-basic");
        Map<String, Integer> h1 = new HashMap<>();
        h1.put("a", 1);
        h1.put("b", 2);
        Map<String, Integer> h2 = new TreeMap<>(h1);
        int manual = ("a".hashCode() ^ Integer.valueOf(1).hashCode())
                + ("b".hashCode() ^ Integer.valueOf(2).hashCode());
        System.out.println("两个等价 map 的 hashCode 相等 -> " + (h1.hashCode() == h2.hashCode()));
        System.out.println("等于各条目哈希之和 -> " + (h1.hashCode() == manual));
        System.out.println("手工计算值 -> " + manual);

        section("isEmpty-basic");
        Map<String, Integer> emptyCheck = new HashMap<>();
        System.out.println("新建 isEmpty -> " + emptyCheck.isEmpty());
        emptyCheck.put("k", 1);
        System.out.println("放入一个后 -> " + emptyCheck.isEmpty());
        emptyCheck.remove("k");
        System.out.println("移除后 -> " + emptyCheck.isEmpty());

        section("keySet-basic");
        Map<String, Integer> keyMap = new LinkedHashMap<>();
        keyMap.put("b", 2);
        keyMap.put("a", 1);
        Set<String> keys = keyMap.keySet();
        System.out.println("keySet -> " + keys);
        keyMap.put("c", 3);
        System.out.println("新增后视图同步 -> " + keys);
        System.out.println("通过视图删除 a -> " + keys.remove("a"));
        System.out.println("删除后原 map -> " + keyMap);

        section("keySet-errors");
        Map<String, Integer> ksErr = new HashMap<>();
        ksErr.put("a", 1);
        try {
            ksErr.keySet().add("b");
        } catch (UnsupportedOperationException ex) {
            System.out.println("keySet 不支持 add -> " + ex.getClass().getSimpleName());
        }

        section("merge-basic");
        Map<String, Integer> freq = new LinkedHashMap<>();
        freq.merge("apple", 1, Integer::sum);
        freq.merge("banana", 1, Integer::sum);
        freq.merge("apple", 1, Integer::sum);
        System.out.println("计数后 -> " + freq);
        System.out.println("合并已有键 -> " + freq.merge("apple", 5, Integer::sum));
        System.out.println("合并后 apple -> " + freq.get("apple"));
        System.out.println("remappingFunction 返回 null 删除 -> " + freq.merge("banana", 1, (oldV, newV) -> null));
        System.out.println("删除后 containsKey(\"banana\") -> " + freq.containsKey("banana"));

        section("merge-errors");
        Map<String, Integer> mergeErr = new HashMap<>();
        try {
            mergeErr.merge("a", null, Integer::sum);
        } catch (NullPointerException ex) {
            System.out.println("value 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            mergeErr.merge("a", 1, null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }

        section("put-basic");
        Map<String, Integer> putMap = new HashMap<>();
        System.out.println("首次 put -> " + putMap.put("a", 1));
        System.out.println("再次 put -> " + putMap.put("a", 2));
        System.out.println("put 新键 -> " + putMap.put("b", 3));
        System.out.println("当前内容 -> " + new TreeMap<>(putMap));

        section("put-errors");
        Map<String, Integer> fixedPut = Collections.unmodifiableMap(new HashMap<String, Integer>());
        try {
            fixedPut.put("a", 1);
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map put -> " + ex.getClass().getSimpleName());
        }
        Map<String, Integer> putTree = new TreeMap<>();
        try {
            putTree.put(null, 1);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
        }

        section("putAll-basic");
        Map<String, Integer> target = new LinkedHashMap<>();
        target.put("a", 1);
        Map<String, Integer> source = new LinkedHashMap<>();
        source.put("a", 10);
        source.put("b", 2);
        target.putAll(source);
        System.out.println("putAll 后 -> " + new TreeMap<>(target));

        section("putAll-errors");
        Map<String, Integer> fixedPutAll = Collections.unmodifiableMap(new HashMap<String, Integer>());
        try {
            fixedPutAll.putAll(Collections.singletonMap("a", 1));
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map putAll -> " + ex.getClass().getSimpleName());
        }
        Map<String, Integer> paErr = new HashMap<>();
        try {
            paErr.putAll(null);
        } catch (NullPointerException ex) {
            System.out.println("源 map 为 null -> " + ex.getClass().getSimpleName());
        }

        section("putIfAbsent-basic");
        Map<String, Integer> pia = new LinkedHashMap<>();
        System.out.println("键缺失时 putIfAbsent -> " + pia.putIfAbsent("a", 1));
        System.out.println("键已存在 putIfAbsent -> " + pia.putIfAbsent("a", 2));
        System.out.println("值保持 -> " + pia.get("a"));
        pia.put("nullable", null);
        System.out.println("值映射到 null 时 putIfAbsent -> " + pia.putIfAbsent("nullable", 7));
        System.out.println("nullable 现在 -> " + pia.get("nullable"));

        section("putIfAbsent-errors");
        Map<String, Integer> fixedPia = Collections.unmodifiableMap(new HashMap<String, Integer>());
        try {
            fixedPia.putIfAbsent("a", 1);
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map putIfAbsent -> " + ex.getClass().getSimpleName());
        }
        Map<String, Integer> piaTree = new TreeMap<>();
        try {
            piaTree.putIfAbsent(null, 1);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
        }

        section("remove-basic");
        Map<String, Integer> rm = new LinkedHashMap<>();
        rm.put("a", 1);
        rm.put("b", 2);
        rm.put("c", 3);
        System.out.println("remove(Object) 删 a -> " + rm.remove("a"));
        System.out.println("remove 不存在的键 -> " + rm.remove("z"));
        System.out.println("remove(key, value) 值不匹配 -> " + rm.remove("b", 99));
        System.out.println("remove(key, value) 值匹配 -> " + rm.remove("b", 2));
        System.out.println("剩余 -> " + rm);

        section("remove-errors");
        Map<String, Integer> fixedRm = Collections.unmodifiableMap(Collections.singletonMap("a", 1));
        try {
            fixedRm.remove("a");
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map remove(key) -> " + ex.getClass().getSimpleName());
        }
        try {
            fixedRm.remove("a", 1);
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map remove(key, value) -> " + ex.getClass().getSimpleName());
        }

        section("replace-basic");
        Map<String, Integer> rep = new LinkedHashMap<>();
        rep.put("a", 1);
        rep.put("b", 2);
        System.out.println("replace(k, v) 存在键返回旧值 -> " + rep.replace("a", 10));
        System.out.println("replace(k, v) 不存在键 -> " + rep.replace("z", 9));
        System.out.println("replace(k, old, new) 旧值不匹配 -> " + rep.replace("b", 99, 20));
        System.out.println("replace(k, old, new) 旧值匹配 -> " + rep.replace("b", 2, 20));
        System.out.println("当前内容 -> " + rep);

        section("replace-errors");
        Map<String, Integer> fixedRep = Collections.unmodifiableMap(Collections.singletonMap("a", 1));
        try {
            fixedRep.replace("a", 2);
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map replace(k, v) -> " + ex.getClass().getSimpleName());
        }
        try {
            fixedRep.replace("a", 1, 2);
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map replace(k, old, new) -> " + ex.getClass().getSimpleName());
        }

        section("replaceAll-basic");
        Map<String, Integer> ra = new LinkedHashMap<>();
        ra.put("a", 1);
        ra.put("b", 2);
        ra.replaceAll((k, v) -> v * 10);
        System.out.println("replaceAll 乘 10 后 -> " + ra);
        ra.replaceAll((k, v) -> k.equals("a") ? v + 1 : v);
        System.out.println("只改 a 后 -> " + ra);

        section("replaceAll-errors");
        Map<String, Integer> raErr = new LinkedHashMap<>();
        raErr.put("a", 1);
        try {
            raErr.replaceAll(null);
        } catch (NullPointerException ex) {
            System.out.println("function 为 null -> " + ex.getClass().getSimpleName());
        }
        Map<String, Integer> fixedRA = Collections.unmodifiableMap(new LinkedHashMap<>(raErr));
        try {
            fixedRA.replaceAll((k, v) -> v + 1);
        } catch (UnsupportedOperationException ex) {
            System.out.println("只读 map replaceAll -> " + ex.getClass().getSimpleName());
        }
    }

    static boolean containsValueNull() {
        Map<String, Integer> m = new LinkedHashMap<>();
        m.put("a", null);
        return m.containsValue(null);
    }
}

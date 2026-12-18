import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class HashMapJob047 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-default");
        HashMap<String, Integer> empty = new HashMap<String, Integer>();
        System.out.println("默认构造: size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
        empty.put("a", 1);
        System.out.println("放入 a=1 后: " + new TreeMap<String, Integer>(empty));

        section("constructors-capacity");
        HashMap<String, Integer> byCapacity = new HashMap<String, Integer>(32);
        byCapacity.put("a", 1);
        byCapacity.put("b", 2);
        HashMap<String, Integer> byBoth = new HashMap<String, Integer>(64, 0.5f);
        byBoth.put("x", 9);
        System.out.println("指定初始容量 32: " + new TreeMap<String, Integer>(byCapacity));
        System.out.println("指定容量 64 和负载因子 0.5: " + new TreeMap<String, Integer>(byBoth));

        section("constructors-copy");
        Map<String, Integer> source = new LinkedHashMap<String, Integer>();
        source.put("a", 1);
        source.put("b", 2);
        HashMap<String, Integer> copy = new HashMap<String, Integer>(source);
        source.put("c", 3);
        System.out.println("从 Map 复制: " + new TreeMap<String, Integer>(copy));
        System.out.println("来源新增 c 后副本仍为: " + new TreeMap<String, Integer>(copy));
        try {
            new HashMap<String, Integer>((Map<String, Integer>) null);
        } catch (NullPointerException ex) {
            System.out.println("传入 null map -> " + ex.getClass().getSimpleName());
        }

        section("constructors-invalid");
        try {
            new HashMap<String, Integer>(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("初始容量 -1 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            new HashMap<String, Integer>(16, 0.0f);
        } catch (IllegalArgumentException ex) {
            System.out.println("负载因子 0 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            new HashMap<String, Integer>(-1, 0.5f);
        } catch (IllegalArgumentException ex) {
            System.out.println("容量 -1 加合法负载因子 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }

        section("clear-basic");
        HashMap<String, Integer> clearMap = new HashMap<String, Integer>();
        clearMap.put("a", 1);
        clearMap.put("b", 2);
        System.out.println("清空前 size=" + clearMap.size());
        clearMap.clear();
        System.out.println("清空后 size=" + clearMap.size() + "，isEmpty=" + clearMap.isEmpty());
        System.out.println("get(\"a\") -> " + clearMap.get("a"));
        System.out.println("清空后再 put: " + clearMap.put("c", 3) + "，size=" + clearMap.size());
        HashMap<String, Integer> alreadyEmpty = new HashMap<String, Integer>();
        alreadyEmpty.clear();
        System.out.println("对空 map 调 clear 也正常: size=" + alreadyEmpty.size());

        section("clone-shallow");
        HashMap<String, StringBuilder> original = new HashMap<String, StringBuilder>();
        StringBuilder shared = new StringBuilder("hi");
        original.put("k", shared);
        @SuppressWarnings("unchecked")
        HashMap<String, StringBuilder> cloned = (HashMap<String, StringBuilder>) original.clone();
        System.out.println("cloned == original -> " + (cloned == original));
        System.out.println("cloned.equals(original) -> " + cloned.equals(original));
        System.out.println("value 是同一个对象（浅拷贝） -> " + (cloned.get("k") == original.get("k")));
        shared.append("!");
        System.out.println("改原 value 后副本也变 -> " + cloned.get("k"));
        cloned.put("k2", new StringBuilder("new"));
        System.out.println("副本新增键不影响原 map -> " + new TreeSet<String>(original.keySet()));

        section("compute-basic");
        HashMap<String, Integer> comp = new HashMap<String, Integer>();
        System.out.println("缺失时 compute(a) 收到旧值 null -> " + comp.compute("a", (k, v) -> v == null ? 1 : v + 1));
        System.out.println("已有值时 compute(a) 收到旧值 -> " + comp.compute("a", (k, v) -> v + 1));
        System.out.println("compute(a) 返回 null 会删除 -> " + comp.compute("a", (k, v) -> null));
        System.out.println("删除后 containsKey(a) -> " + comp.containsKey("a"));
        comp.put("b", 5);
        try {
            comp.compute("b", (k, v) -> {
                throw new IllegalStateException("计算失败");
            });
        } catch (IllegalStateException ex) {
            System.out.println("函数抛异常透传 -> " + ex.getMessage());
        }
        System.out.println("抛异常后原映射保留 -> " + comp.get("b"));

        section("compute-errors");
        HashMap<String, Integer> compErr = new HashMap<String, Integer>();
        try {
            compErr.compute("a", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        System.out.println("HashMap 允许 null 键 -> " + compErr.compute(null, (k, v) -> 42));
        System.out.println("null 键映射可读 -> " + compErr.get(null));

        section("computeIfAbsent-basic");
        HashMap<String, Integer> cia = new HashMap<String, Integer>();
        final int[] calls = {0};
        System.out.println("缺失时计算 -> " + cia.computeIfAbsent("a", k -> { calls[0]++; return 10; }));
        System.out.println("已有非 null 映射不调用函数 -> " + cia.computeIfAbsent("a", k -> { calls[0]++; return 99; }));
        System.out.println("函数调用次数 -> " + calls[0]);
        cia.put("n", null);
        System.out.println("映射为 null 视为缺失并计算 -> " + cia.computeIfAbsent("n", k -> 20));
        System.out.println("函数返回 null 不写入 -> " + cia.computeIfAbsent("z", k -> null) + "，containsKey(z) -> " + cia.containsKey("z"));

        section("computeIfAbsent-errors");
        HashMap<String, String> ciaErr = new HashMap<String, String>();
        try {
            ciaErr.computeIfAbsent("a", null);
        } catch (NullPointerException ex) {
            System.out.println("mappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        System.out.println("null 键也可计算 -> " + ciaErr.computeIfAbsent(null, k -> "null-key-value"));

        section("computeIfPresent-basic");
        HashMap<String, Integer> cip = new HashMap<String, Integer>();
        cip.put("a", 1);
        final int[] cipCalls = {0};
        System.out.println("存在时计算 -> " + cip.computeIfPresent("a", (k, v) -> { cipCalls[0]++; return v + 10; }));
        System.out.println("缺失时不计算 -> " + cip.computeIfPresent("missing", (k, v) -> { cipCalls[0]++; return 1; }));
        cip.put("n", null);
        System.out.println("映射为 null 时不计算 -> " + cip.computeIfPresent("n", (k, v) -> { cipCalls[0]++; return 2; }));
        System.out.println("函数调用次数 -> " + cipCalls[0]);
        System.out.println("函数返回 null 移除映射 -> " + cip.computeIfPresent("a", (k, v) -> null) + "，containsKey(a) -> " + cip.containsKey("a"));

        section("computeIfPresent-errors");
        HashMap<String, Integer> cipErr = new HashMap<String, Integer>();
        cipErr.put("a", 1);
        try {
            cipErr.computeIfPresent("a", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        System.out.println("原映射未受影响 -> " + cipErr.get("a"));

        section("containsKey-basic");
        HashMap<String, Integer> ck = new HashMap<String, Integer>();
        ck.put("a", 1);
        ck.put(null, 2);
        ck.put("nullVal", null);
        System.out.println("containsKey(\"a\") -> " + ck.containsKey("a"));
        System.out.println("containsKey(\"missing\") -> " + ck.containsKey("missing"));
        System.out.println("containsKey(null) -> " + ck.containsKey(null));
        System.out.println("值为 null 但键存在 -> " + ck.containsKey("nullVal"));
        System.out.println("内容相同的新 String 也能命中 -> " + ck.containsKey(new String("a")));

        section("containsValue-basic");
        HashMap<String, Integer> cv = new HashMap<String, Integer>();
        System.out.println("空 map containsValue(1) -> " + cv.containsValue(1));
        cv.put("a", 1);
        cv.put("b", 2);
        cv.put("nullVal", null);
        System.out.println("containsValue(2) -> " + cv.containsValue(2));
        System.out.println("containsValue(99) -> " + cv.containsValue(99));
        System.out.println("用相等的 Integer 对象 -> " + cv.containsValue(new Integer(1)));
        System.out.println("containsValue(null) -> " + cv.containsValue(null));

        section("entrySet-basic");
        HashMap<String, Integer> es = new HashMap<String, Integer>();
        es.put("a", 1);
        es.put("b", 2);
        Set<Map.Entry<String, Integer>> entries = es.entrySet();
        System.out.println("entrySet size -> " + entries.size());
        for (Map.Entry<String, Integer> entry : entries) {
            if ("a".equals(entry.getKey())) {
                entry.setValue(100);
            }
        }
        System.out.println("setValue 后 map 变为 -> " + new TreeMap<String, Integer>(es));
        es.put("c", 3);
        System.out.println("map 修改后视图 size -> " + entries.size());
        Iterator<Map.Entry<String, Integer>> it = entries.iterator();
        while (it.hasNext()) {
            if ("b".equals(it.next().getKey())) {
                it.remove();
            }
        }
        System.out.println("经迭代器删除 b 后 map -> " + new TreeMap<String, Integer>(es));
        try {
            entries.add(new AbstractMap.SimpleEntry<String, Integer>("x", 9));
        } catch (UnsupportedOperationException ex) {
            System.out.println("entrySet.add -> " + ex.getClass().getSimpleName());
        }

        section("forEach-basic");
        HashMap<String, Integer> fe = new HashMap<String, Integer>();
        fe.put("a", 1);
        fe.put("b", 2);
        fe.put("c", 3);
        Map<String, Integer> collected = new TreeMap<String, Integer>();
        fe.forEach((k, v) -> collected.put(k, v * 10));
        System.out.println("forEach 收集并放大 10 倍 -> " + collected);
        final int[] sum = {0};
        fe.forEach((k, v) -> sum[0] += v);
        System.out.println("forEach 求和 -> " + sum[0]);
        try {
            fe.forEach(null);
        } catch (NullPointerException ex) {
            System.out.println("action 为 null -> " + ex.getClass().getSimpleName());
        }

        section("get-basic");
        HashMap<String, Integer> g = new HashMap<String, Integer>();
        g.put("a", 1);
        g.put("nullVal", null);
        g.put(null, 7);
        System.out.println("get(\"a\") -> " + g.get("a"));
        System.out.println("get(\"missing\") -> " + g.get("missing"));
        System.out.println("映射到 null 的键 get -> " + g.get("nullVal") + "，containsKey -> " + g.containsKey("nullVal"));
        System.out.println("get(null) -> " + g.get(null));
        System.out.println("相等的 String 键可命中 -> " + g.get(new String("a")));

        section("getOrDefault-basic");
        HashMap<String, Integer> god = new HashMap<String, Integer>();
        god.put("a", 1);
        god.put("nullVal", null);
        System.out.println("存在键 -> " + god.getOrDefault("a", -1));
        System.out.println("缺失键 -> " + god.getOrDefault("missing", -1));
        System.out.println("映射到 null 的键 -> " + god.getOrDefault("nullVal", -1));
        System.out.println("查询不会写入映射 -> containsKey(missing)=" + god.containsKey("missing"));
        System.out.println("null 键缺失时也能取默认值 -> " + god.getOrDefault(null, 0));

        section("isEmpty-basic");
        HashMap<String, Integer> ie = new HashMap<String, Integer>();
        System.out.println("新建 isEmpty -> " + ie.isEmpty());
        ie.put("a", 1);
        System.out.println("put 后 isEmpty -> " + ie.isEmpty());
        ie.remove("a");
        System.out.println("remove 后 isEmpty -> " + ie.isEmpty());
        ie.put("b", 2);
        ie.clear();
        System.out.println("clear 后 isEmpty -> " + ie.isEmpty());

        section("keySet-basic");
        HashMap<String, Integer> ks = new HashMap<String, Integer>();
        ks.put("a", 1);
        ks.put("b", 2);
        Set<String> keys = ks.keySet();
        System.out.println("keySet 排序后 -> " + new TreeSet<String>(keys));
        ks.put("c", 3);
        System.out.println("map 新增键后视图 size -> " + keys.size());
        System.out.println("keys.remove(\"b\") -> " + keys.remove("b") + "，map 剩余 size -> " + ks.size());
        System.out.println("被删键在 map 中 -> " + ks.containsKey("b"));
        try {
            keys.add("x");
        } catch (UnsupportedOperationException ex) {
            System.out.println("keySet.add -> " + ex.getClass().getSimpleName());
        }

        section("merge-basic");
        HashMap<String, String> mg = new HashMap<String, String>();
        System.out.println("缺失时直接放入 value -> " + mg.merge("a", "1", String::concat));
        System.out.println("已有值时合并 -> " + mg.merge("a", "2", String::concat));
        System.out.println("remappingFunction 收到 (旧值, 新值) -> " + mg.merge("a", "3", (oldV, newV) -> oldV + "+" + newV));
        System.out.println("函数返回 null 移除映射 -> " + mg.merge("a", "x", (oldV, newV) -> null) + "，containsKey(a) -> " + mg.containsKey("a"));
        mg.put("n", null);
        final boolean[] merged = {false};
        String nullResult = mg.merge("n", "fresh", (oldV, newV) -> {
            merged[0] = true;
            return oldV + newV;
        });
        System.out.println("映射为 null 时直接使用 value -> " + nullResult + "，函数调用=" + merged[0]);
        System.out.println("null 键也能 merge -> " + mg.merge(null, "nk", String::concat));

        section("merge-errors");
        HashMap<String, String> mgErr = new HashMap<String, String>();
        try {
            mgErr.merge("a", null, String::concat);
        } catch (NullPointerException ex) {
            System.out.println("value 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            mgErr.merge("a", "v", null);
        } catch (NullPointerException ex) {
            System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
        }
        System.out.println("失败后 map 仍为空 -> " + mgErr.isEmpty());

        section("put-basic");
        HashMap<String, Integer> pt = new HashMap<String, Integer>();
        System.out.println("首次 put 返回 null -> " + pt.put("a", 1));
        System.out.println("覆盖 put 返回旧值 -> " + pt.put("a", 2));
        System.out.println("a 的当前值 -> " + pt.get("a"));
        pt.put("nullVal", null);
        System.out.println("覆盖 null 值返回旧值 -> " + pt.put("nullVal", 5));
        System.out.println("对映射为 null 的键 put 也返回 null -> " + pt.put("nullVal", null));
        System.out.println("null 键可 put -> " + pt.put(null, 9));
        System.out.println("size -> " + pt.size());

        section("putAll-basic");
        HashMap<String, Integer> pa = new HashMap<String, Integer>();
        pa.put("a", 1);
        Map<String, Integer> more = new HashMap<String, Integer>();
        more.put("b", 2);
        more.put("a", 100);
        pa.putAll(more);
        System.out.println("putAll 后（a 被覆盖） -> " + new TreeMap<String, Integer>(pa));
        pa.putAll(new HashMap<String, Integer>());
        System.out.println("putAll 空 map 后 size -> " + pa.size());
        try {
            pa.putAll(null);
        } catch (NullPointerException ex) {
            System.out.println("putAll(null) -> " + ex.getClass().getSimpleName());
        }

        section("putIfAbsent-basic");
        HashMap<String, Integer> pia = new HashMap<String, Integer>();
        System.out.println("缺失时放入并返回 null -> " + pia.putIfAbsent("a", 1));
        System.out.println("已有时不覆盖并返回旧值 -> " + pia.putIfAbsent("a", 99));
        System.out.println("a 的值仍为 -> " + pia.get("a"));
        pia.put("n", null);
        System.out.println("映射为 null 时替换并返回旧值 -> " + pia.putIfAbsent("n", 5));
        System.out.println("n 的值变为 -> " + pia.get("n"));
        System.out.println("null 键可 putIfAbsent -> " + pia.putIfAbsent(null, 7));

        section("remove-basic");
        HashMap<String, Integer> rm = new HashMap<String, Integer>();
        rm.put("a", 1);
        rm.put("b", 2);
        rm.put("c", 3);
        rm.put("nullVal", null);
        System.out.println("remove(\"a\") 返回旧值 -> " + rm.remove("a"));
        System.out.println("remove 不存在的键 -> " + rm.remove("z"));
        System.out.println("对映射到 null 的键 remove -> " + rm.remove("nullVal") + "，containsKey -> " + rm.containsKey("nullVal"));
        System.out.println("remove(b, 99) 值不匹配 -> " + rm.remove("b", 99));
        System.out.println("remove(b, 2) 值匹配 -> " + rm.remove("b", 2));
        System.out.println("remove(missing, null) -> " + rm.remove("missing", null));
        rm.put("n", null);
        System.out.println("remove(n, null) 删除 null 值映射 -> " + rm.remove("n", null));
        System.out.println("剩余 -> " + new TreeMap<String, Integer>(rm));

        section("replace-basic");
        HashMap<String, Integer> rp = new HashMap<String, Integer>();
        rp.put("a", 1);
        rp.put("nullVal", null);
        System.out.println("replace(a, 10) 返回旧值 -> " + rp.replace("a", 10));
        System.out.println("a 现在的值 -> " + rp.get("a"));
        System.out.println("replace 不存在的键 -> " + rp.replace("missing", 5) + "，containsKey -> " + rp.containsKey("missing"));
        System.out.println("replace(nullVal, 3) 返回 null 但会写入 -> " + rp.replace("nullVal", 3) + "，当前值 -> " + rp.get("nullVal"));
        System.out.println("replace(a, 10, 20) 两项匹配 -> " + rp.replace("a", 10, 20) + "，当前值 -> " + rp.get("a"));
        System.out.println("replace(a, 10, 30) 旧值不匹配 -> " + rp.replace("a", 10, 30) + "，当前值仍为 -> " + rp.get("a"));
        System.out.println("replace(missing, 1, 2) -> " + rp.replace("missing", 1, 2));
        rp.put("n", null);
        System.out.println("replace(n, null, 8) 匹配 null -> " + rp.replace("n", null, 8) + "，当前值 -> " + rp.get("n"));

        section("replaceAll-basic");
        HashMap<String, Integer> ra = new HashMap<String, Integer>();
        ra.put("a", 1);
        ra.put("b", 2);
        ra.put("c", 3);
        ra.replaceAll((k, v) -> v * 10);
        System.out.println("所有值乘 10 -> " + new TreeMap<String, Integer>(ra));
        ra.replaceAll((k, v) -> "b".equals(k) ? null : v + 1);
        System.out.println("返回 null 时该键的值变为 null -> " + new TreeMap<String, Integer>(ra));
        try {
            ra.replaceAll(null);
        } catch (NullPointerException ex) {
            System.out.println("function 为 null -> " + ex.getClass().getSimpleName());
        }

        section("size-basic");
        HashMap<String, Integer> sz = new HashMap<String, Integer>();
        System.out.println("新建 size -> " + sz.size());
        sz.put("a", 1);
        sz.put("b", 2);
        System.out.println("put 两个键后 size -> " + sz.size());
        sz.put("a", 99);
        System.out.println("覆盖同一个键 size 不变 -> " + sz.size());
        sz.remove("b");
        System.out.println("remove 一个键后 size -> " + sz.size());
        sz.put(null, 0);
        System.out.println("null 键也计数 -> " + sz.size());
        sz.clear();
        System.out.println("clear 后 size -> " + sz.size());

        section("class-overview");
        HashMap<String, Integer> scores = new HashMap<String, Integer>();
        scores.put("alice", 90);
        scores.put("bob", 85);
        scores.put("alice", 95);
        System.out.println("size -> " + scores.size());
        System.out.println("按 key 排序查看 -> " + new TreeMap<String, Integer>(scores));
        System.out.println("get(alice) -> " + scores.get("alice"));
        System.out.println("containsKey(carol) -> " + scores.containsKey("carol"));
        scores.putIfAbsent("carol", 80);
        System.out.println("putIfAbsent 后 containsKey(carol) -> " + scores.containsKey("carol"));
        scores.merge("bob", 5, Integer::sum);
        System.out.println("merge 后 bob -> " + scores.get("bob"));
        System.out.println("remove(alice) -> " + scores.remove("alice") + "，剩余 size -> " + scores.size());
    }
}

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class LinkedHashMapJob069 {

    static class BoundedMap extends LinkedHashMap<String, Integer> {
        private final int maxEntries;

        BoundedMap(int maxEntries) {
            super(16, 0.75f, false);
            this.maxEntries = maxEntries;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Integer> value) {
            return size() > maxEntries;
        }
    }

    static class LRUCache extends LinkedHashMap<String, Integer> {
        private final int maxEntries;

        LRUCache(int maxEntries) {
            super(16, 0.75f, true);
            this.maxEntries = maxEntries;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Integer> value) {
            return size() > maxEntries;
        }
    }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        {
            Map<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("banana", 2);
            map.put("apple", 1);
            map.put("cherry", 3);
            System.out.println("插入顺序 -> " + map);
            map.put("banana", 20);
            System.out.println("重复 put 已有键后 -> " + map);
            System.out.println("keySet 顺序 -> " + map.keySet());
        }
        section("class-access-order");
        {
            LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
            access.put("a", 1);
            access.put("b", 2);
            access.put("c", 3);
            System.out.println("初始顺序 -> " + access);
            access.get("a");
            System.out.println("get(\"a\") 之后 -> " + access);
        }
        section("class-lru");
        {
            LRUCache cache = new LRUCache(2);
            cache.put("a", 1);
            cache.put("b", 2);
            cache.put("c", 3);
            System.out.println("放满 3 个后 -> " + cache);
            cache.get("b");
            cache.put("d", 4);
            System.out.println("访问 b 再放入 d 后 -> " + cache);
        }
        section("constructors-default");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("b", 2);
            map.put("a", 1);
            System.out.println("size -> " + map.size());
            System.out.println("迭代顺序 -> " + map);
            System.out.println("get(\"a\") -> " + map.get("a"));
        }
        section("constructors-capacity");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(32);
            map.put("k", 1);
            System.out.println("内容 -> " + map);
            try {
                new LinkedHashMap<String, Integer>(-1);
            } catch (IllegalArgumentException ex) {
                System.out.println("负初始容量 -> " + ex.getClass().getName());
            }
        }
        section("constructors-load");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(32, 0.5f);
            map.put("x", 1);
            System.out.println("内容 -> " + map);
            try {
                new LinkedHashMap<String, Integer>(16, 0.0f);
            } catch (IllegalArgumentException ex) {
                System.out.println("负载因子为 0 -> " + ex.getClass().getName());
            }
            try {
                new LinkedHashMap<String, Integer>(-1, 0.5f);
            } catch (IllegalArgumentException ex) {
                System.out.println("负初始容量 -> " + ex.getClass().getName());
            }
        }
        section("constructors-access-order");
        {
            LinkedHashMap<String, Integer> insertion = new LinkedHashMap<String, Integer>(16, 0.75f, false);
            LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
            insertion.put("a", 1);
            insertion.put("b", 2);
            insertion.put("c", 3);
            access.put("a", 1);
            access.put("b", 2);
            access.put("c", 3);
            insertion.get("a");
            access.get("a");
            System.out.println("false（插入顺序）-> " + insertion);
            System.out.println("true（访问顺序）-> " + access);
        }
        section("constructors-map");
        {
            Map<String, Integer> source = new LinkedHashMap<String, Integer>();
            source.put("b", 2);
            source.put("a", 1);
            LinkedHashMap<String, Integer> copy = new LinkedHashMap<String, Integer>(source);
            System.out.println("复制内容与顺序 -> " + copy);
            source.put("c", 3);
            System.out.println("修改原 map 不影响副本 -> " + copy);
            try {
                new LinkedHashMap<String, Integer>((Map<String, Integer>) null);
            } catch (NullPointerException ex) {
                System.out.println("null map -> " + ex.getClass().getSimpleName());
            }
        }
        section("clear-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("a", 1);
            map.put("b", 2);
            Set<String> keys = map.keySet();
            System.out.println("clear 前 -> " + map);
            map.clear();
            System.out.println("clear 后 -> " + map + ", isEmpty -> " + map.isEmpty());
            System.out.println("keySet 视图同步清空 -> " + keys);
            map.put("c", 3);
            System.out.println("清空后可继续使用 -> " + map);
        }
        section("containsValue-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("a", 1);
            map.put("b", 2);
            map.put("c", 2);
            System.out.println("containsValue(2) -> " + map.containsValue(2));
            System.out.println("containsValue(1) -> " + map.containsValue(1));
            System.out.println("containsValue(9) -> " + map.containsValue(9));
            System.out.println("containsValue(null) -> " + map.containsValue(null));
            map.put("d", null);
            System.out.println("放入 null 值后 containsValue(null) -> " + map.containsValue(null));
        }
        section("entrySet-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("b", 2);
            map.put("a", 1);
            map.put("c", 3);
            Set<Map.Entry<String, Integer>> entries = map.entrySet();
            System.out.println("entrySet 顺序 -> " + entries);
            for (Map.Entry<String, Integer> entry : entries) {
                if ("a".equals(entry.getKey())) {
                    entry.setValue(10);
                }
            }
            System.out.println("setValue 后 map -> " + map);
            map.put("d", 4);
            System.out.println("map 新增后视图 size -> " + entries.size());
            Iterator<Map.Entry<String, Integer>> it = entries.iterator();
            while (it.hasNext()) {
                if ("b".equals(it.next().getKey())) {
                    it.remove();
                }
            }
            System.out.println("经迭代器删除 b 后 -> " + map);
            try {
                entries.add(new AbstractMap.SimpleEntry<String, Integer>("x", 9));
            } catch (UnsupportedOperationException ex) {
                System.out.println("entrySet.add -> " + ex.getClass().getSimpleName());
            }
        }
        section("forEach-order");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("b", 2);
            map.put("a", 1);
            map.put("c", 3);
            StringBuilder order = new StringBuilder();
            map.forEach((k, v) -> order.append(k).append('=').append(v).append(' '));
            System.out.println("遍历顺序 -> " + order.toString().trim());
            LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
            access.put("x", 1);
            access.put("y", 2);
            access.get("x");
            StringBuilder accessOrder = new StringBuilder();
            access.forEach((k, v) -> accessOrder.append(k).append(' '));
            System.out.println("访问顺序 map -> " + accessOrder.toString().trim());
            try {
                map.forEach(null);
            } catch (NullPointerException ex) {
                System.out.println("null action -> " + ex.getClass().getSimpleName());
            }
        }
        section("get-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("a", 1);
            map.put("b", null);
            map.put(null, 9);
            System.out.println("get(\"a\") -> " + map.get("a"));
            System.out.println("get(\"z\") -> " + map.get("z"));
            System.out.println("get(\"b\")（映射为 null）-> " + map.get("b")
                    + ", containsKey(\"b\") -> " + map.containsKey("b"));
            System.out.println("get(null) -> " + map.get(null));
        }
        section("get-access-order");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(16, 0.75f, true);
            map.put("a", 1);
            map.put("b", 2);
            map.put("c", 3);
            System.out.println("get 前 -> " + map);
            map.get("a");
            System.out.println("get(\"a\") 后 -> " + map);
            map.get("missing");
            System.out.println("get 不存在的键后 -> " + map);
        }
        section("getOrDefault-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("a", 1);
            map.put("b", null);
            System.out.println("getOrDefault(\"a\", 99) -> " + map.getOrDefault("a", 99));
            System.out.println("getOrDefault(\"z\", 99) -> " + map.getOrDefault("z", 99));
            System.out.println("getOrDefault(\"b\", 99)（值为 null）-> " + map.getOrDefault("b", 99));
            System.out.println("查询不写入键 -> containsKey(\"z\") = " + map.containsKey("z"));
            LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
            access.put("x", 1);
            access.put("y", 2);
            access.getOrDefault("x", 0);
            System.out.println("访问顺序 map 上 getOrDefault 命中后 -> " + access);
        }
        section("keySet-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("c", 3);
            map.put("a", 1);
            map.put("b", 2);
            Set<String> keys = map.keySet();
            System.out.println("keySet 顺序 -> " + keys);
            map.put("d", 4);
            System.out.println("map 新增 d 后 -> " + keys);
            System.out.println("keys.remove(\"a\") -> " + keys.remove("a") + ", map -> " + map);
            try {
                keys.add("z");
            } catch (UnsupportedOperationException ex) {
                System.out.println("keySet.add -> " + ex.getClass().getSimpleName());
            }
        }
        section("removeEldestEntry-basic");
        {
            BoundedMap map = new BoundedMap(2);
            map.put("a", 1);
            map.put("b", 2);
            System.out.println("放入两个 -> " + map);
            map.put("c", 3);
            System.out.println("放入第三个后 -> " + map);
            BoundedMap empty = new BoundedMap(0);
            empty.put("only", 1);
            System.out.println("上限为 0 时放入一个 -> " + empty);
            LinkedHashMap<String, Integer> normal = new LinkedHashMap<String, Integer>();
            normal.put("a", 1);
            normal.put("b", 2);
            normal.put("c", 3);
            System.out.println("默认实现不删除 -> " + normal);
        }
        section("removeEldestEntry-lru");
        {
            // LRUCache 继承 LinkedHashMap 并重写 removeEldestEntry
            LRUCache cache = new LRUCache(2);
            cache.put("a", 1);
            cache.put("b", 2);
            System.out.println("放入 a、b -> " + cache);
            cache.get("a");
            System.out.println("访问 a 后 -> " + cache);
            cache.put("c", 3);
            System.out.println("放入 c 后淘汰最久未访问的 -> " + cache);
        }
        section("replaceAll-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("b", 2);
            map.put("a", 1);
            map.put("c", 3);
            map.replaceAll((k, v) -> v * 10);
            System.out.println("所有值乘 10 -> " + map);
            map.replaceAll((k, v) -> null);
            System.out.println("函数返回 null -> " + map);
            try {
                map.replaceAll(null);
            } catch (NullPointerException ex) {
                System.out.println("null function -> " + ex.getClass().getSimpleName());
            }
        }
        section("values-basic");
        {
            LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
            map.put("b", 2);
            map.put("a", 1);
            map.put("c", 2);
            Collection<Integer> values = map.values();
            System.out.println("values 顺序 -> " + values);
            System.out.println("contains(2) -> " + values.contains(2));
            values.remove(2);
            System.out.println("values.remove(2) 后 map -> " + map);
            map.put("d", 4);
            System.out.println("map 新增 d 后 values -> " + values);
            System.out.println("转成列表 -> " + new ArrayList<Integer>(values));
            try {
                values.add(5);
            } catch (UnsupportedOperationException ex) {
                System.out.println("values.add -> " + ex.getClass().getSimpleName());
            }
        }
    }
}

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * AbstractMap 的骨架实现：只实现 entrySet() 得到只读 map，再重写 put() 得到可改 map；
 * 其余方法（get / containsKey / remove / keySet / values / equals / hashCode / toString 等）
 * 全部由 AbstractMap 的默认实现提供。
 */
public class AbstractMapBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static boolean sameKey(Object a, Object b) {
        return a == null ? b == null : a.equals(b);
    }

    /** 只实现 entrySet() 的骨架 map：内部用 ArrayList 保存条目，迭代顺序即插入顺序。 */
    static class SimpleMap<K, V> extends AbstractMap<K, V> {
        final List<Map.Entry<K, V>> entries = new ArrayList<Map.Entry<K, V>>();

        @Override
        public Set<Map.Entry<K, V>> entrySet() {
            return new AbstractSet<Map.Entry<K, V>>() {
                @Override
                public Iterator<Map.Entry<K, V>> iterator() {
                    final Iterator<Map.Entry<K, V>> it = entries.iterator();
                    return new Iterator<Map.Entry<K, V>>() {
                        @Override
                        public boolean hasNext() {
                            return it.hasNext();
                        }

                        @Override
                        public Map.Entry<K, V> next() {
                            return it.next();
                        }

                        @Override
                        public void remove() {
                            it.remove();
                        }
                    };
                }

                @Override
                public int size() {
                    return entries.size();
                }
            };
        }
    }

    /** 可修改版本：额外重写 put，putAll / clear 等默认实现随之可用。 */
    static class ModifiableMap<K, V> extends SimpleMap<K, V> {
        @Override
        public V put(K key, V value) {
            for (Map.Entry<K, V> e : entries) {
                if (sameKey(key, e.getKey())) {
                    return e.setValue(value);
                }
            }
            entries.add(new AbstractMap.SimpleEntry<K, V>(key, value));
            return null;
        }
    }

    /** entrySet 迭代器不支持 remove 的只读 map，用来演示默认实现抛 UnsupportedOperationException。 */
    static class FixedMap<K, V> extends AbstractMap<K, V> {
        final List<Map.Entry<K, V>> entries = new ArrayList<Map.Entry<K, V>>();

        @Override
        public Set<Map.Entry<K, V>> entrySet() {
            return new AbstractSet<Map.Entry<K, V>>() {
                @Override
                public Iterator<Map.Entry<K, V>> iterator() {
                    final Iterator<Map.Entry<K, V>> it = entries.iterator();
                    return new Iterator<Map.Entry<K, V>>() {
                        @Override
                        public boolean hasNext() {
                            return it.hasNext();
                        }

                        @Override
                        public Map.Entry<K, V> next() {
                            return it.next();
                        }
                    };
                }

                @Override
                public int size() {
                    return entries.size();
                }
            };
        }
    }

    /** 暴露 AbstractMap 的 protected clone()：保存一个指向本对象的可克隆子类。 */
    static class CloneableMap<K, V> extends ModifiableMap<K, V> implements Cloneable {
        @Override
        public CloneableMap<K, V> clone() {
            try {
                @SuppressWarnings("unchecked")
                CloneableMap<K, V> copy = (CloneableMap<K, V>) super.clone();
                return copy;
            } catch (CloneNotSupportedException e) {
                throw new AssertionError(e);
            }
        }
    }

    public static void main(String[] args) {
        section("AbstractMap-subclass");
        SimpleMap<String, Integer> base = new SimpleMap<String, Integer>();
        base.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        System.out.println("只实现 entrySet 的只读 map: " + base);
        try {
            base.put("b", 2);
        } catch (UnsupportedOperationException e) {
            System.out.println("默认 put 抛: " + e.getClass().getSimpleName());
        }
        ModifiableMap<String, Integer> mod = new ModifiableMap<String, Integer>();
        mod.put("a", 1);
        mod.put("b", 2);
        System.out.println("重写 put 后可修改: " + mod + "，containsKey(b): " + mod.containsKey("b"));

        section("AbstractMap-constructor");
        AbstractMap<String, Integer> anonymous = new AbstractMap<String, Integer>() {
            @Override
            public Set<Map.Entry<String, Integer>> entrySet() {
                SimpleMap<String, Integer> backing = new SimpleMap<String, Integer>();
                backing.entries.add(new AbstractMap.SimpleEntry<String, Integer>("甲", 1));
                return backing.entrySet();
            }
        };
        System.out.println("匿名子类 toString: " + anonymous + "，size: " + anonymous.size());
        System.out.println("get: " + anonymous.get("甲"));

        section("entrySet-view");
        SimpleMap<String, Integer> sm = new SimpleMap<String, Integer>();
        sm.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        sm.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", 2));
        System.out.println("entrySet size: " + sm.entrySet().size());
        StringBuilder listing = new StringBuilder();
        for (Map.Entry<String, Integer> e : sm.entrySet()) {
            if (listing.length() > 0) {
                listing.append("; ");
            }
            listing.append(e.getKey()).append(" -> ").append(e.getValue());
        }
        System.out.println("遍历条目: " + listing);
        Map.Entry<String, Integer> first = sm.entrySet().iterator().next();
        System.out.println("setValue 返回旧值: " + first.setValue(10) + "，map.get: " + sm.get("a"));
        Iterator<Map.Entry<String, Integer>> it = sm.entrySet().iterator();
        it.next();
        it.remove();
        System.out.println("迭代器 remove 后 map: " + sm);

        section("size");
        System.out.println("空 map size: " + new SimpleMap<String, Integer>().size());
        SimpleMap<String, Integer> two = new SimpleMap<String, Integer>();
        two.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        two.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", 2));
        System.out.println("两元素 size: " + two.size());

        section("isEmpty");
        SimpleMap<String, Integer> empty = new SimpleMap<String, Integer>();
        System.out.println("空 map isEmpty: " + empty.isEmpty());
        empty.entries.add(new AbstractMap.SimpleEntry<String, Integer>("x", 1));
        System.out.println("加一个元素后 isEmpty: " + empty.isEmpty());

        section("containsKey");
        ModifiableMap<String, Integer> ck = new ModifiableMap<String, Integer>();
        ck.put("a", 1);
        ck.put(null, 9);
        System.out.println("containsKey(\"a\"): " + ck.containsKey("a"));
        System.out.println("containsKey(\"z\"): " + ck.containsKey("z"));
        System.out.println("containsKey(null): " + ck.containsKey(null));

        section("containsValue");
        ModifiableMap<String, Integer> cv = new ModifiableMap<String, Integer>();
        cv.put("a", 1);
        cv.put("b", null);
        System.out.println("containsValue(1): " + cv.containsValue(1));
        System.out.println("containsValue(2): " + cv.containsValue(2));
        System.out.println("containsValue(null): " + cv.containsValue(null));

        section("get");
        ModifiableMap<String, Integer> g = new ModifiableMap<String, Integer>();
        g.put("a", 1);
        g.put("nil", null);
        g.put(null, 7);
        System.out.println("get(\"a\"): " + g.get("a"));
        System.out.println("get(null): " + g.get(null));
        System.out.println("get(\"missing\"): " + g.get("missing"));
        System.out.println("值为 null 与键不存在都返回 null: " + (g.get("nil") == null) + " / " + (g.get("missing") == null));

        section("put");
        SimpleMap<String, Integer> readonly = new SimpleMap<String, Integer>();
        readonly.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        try {
            readonly.put("b", 2);
        } catch (UnsupportedOperationException e) {
            System.out.println("未重写 put 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        ModifiableMap<String, Integer> pm = new ModifiableMap<String, Integer>();
        System.out.println("新键 put 返回: " + pm.put("a", 1));
        System.out.println("已有键 put 返回旧值: " + pm.put("a", 2) + "，现在是 " + pm.get("a"));

        section("remove");
        ModifiableMap<String, Integer> rm = new ModifiableMap<String, Integer>();
        rm.put("a", 1);
        rm.put("b", 2);
        rm.put(null, 9);
        System.out.println("remove(\"a\") 返回旧值: " + rm.remove("a") + "，剩下: " + rm);
        System.out.println("remove(\"missing\") 返回: " + rm.remove("missing"));
        System.out.println("remove(null) 返回旧值: " + rm.remove(null) + "，剩下: " + rm);
        FixedMap<String, Integer> fixedRemove = new FixedMap<String, Integer>();
        fixedRemove.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        try {
            fixedRemove.remove("a");
        } catch (UnsupportedOperationException e) {
            System.out.println("迭代器不支持 remove 时抛: " + e.getClass().getSimpleName());
        }
        System.out.println("不存在的键不触发删除，不抛异常: " + fixedRemove.remove("z"));

        section("putAll");
        ModifiableMap<String, Integer> pa = new ModifiableMap<String, Integer>();
        pa.put("a", 1);
        Map<String, Integer> more = new LinkedHashMap<String, Integer>();
        more.put("a", 10);
        more.put("b", 20);
        pa.putAll(more);
        System.out.println("putAll 后: " + pa);
        FixedMap<String, Integer> fixed = new FixedMap<String, Integer>();
        fixed.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        try {
            fixed.putAll(more);
        } catch (UnsupportedOperationException e) {
            System.out.println("只读 map putAll 非空 map 抛: " + e.getClass().getSimpleName());
        }
        try {
            fixed.putAll(new LinkedHashMap<String, Integer>());
            System.out.println("putAll 空 map 不抛异常，仍是: " + fixed);
        } catch (UnsupportedOperationException e) {
            System.out.println("不该出现");
        }

        section("clear");
        ModifiableMap<String, Integer> cl = new ModifiableMap<String, Integer>();
        cl.put("a", 1);
        cl.put("b", 2);
        cl.clear();
        System.out.println("clear 后: " + cl + "，isEmpty: " + cl.isEmpty());
        FixedMap<String, Integer> fixedClear = new FixedMap<String, Integer>();
        fixedClear.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        try {
            fixedClear.clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("entrySet 不支持 clear 时抛: " + e.getClass().getSimpleName());
        }

        section("keySet");
        ModifiableMap<String, Integer> ks = new ModifiableMap<String, Integer>();
        ks.put("a", 1);
        ks.put("b", 2);
        Set<String> keys = ks.keySet();
        System.out.println("keySet: " + keys + "，size: " + keys.size() + "，contains(\"a\"): " + keys.contains("a"));
        System.out.println("重复调用返回同一个缓存实例: " + (keys == ks.keySet()));
        ks.put("c", 3);
        System.out.println("map 变化反映到视图: " + keys);
        keys.remove("b");
        System.out.println("从 keySet 删除后 map: " + ks);

        section("values");
        ModifiableMap<String, Object> vs = new ModifiableMap<String, Object>();
        vs.put("a", "甲");
        vs.put("b", "乙");
        vs.put("c", "甲");
        java.util.Collection<Object> vals = vs.values();
        System.out.println("values: " + vals + "，size: " + vals.size() + "，contains(\"甲\"): " + vals.contains("甲"));
        System.out.println("重复调用返回同一个缓存实例: " + (vals == vs.values()));
        vals.remove("甲");
        System.out.println("从 values 删除第一个 \"甲\" 后 map: " + vs);

        section("equals");
        SimpleMap<String, Integer> m1 = new SimpleMap<String, Integer>();
        m1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        m1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", null));
        Map<String, Integer> hash = new LinkedHashMap<String, Integer>();
        hash.put("a", 1);
        hash.put("b", null);
        System.out.println("与另一种 Map 实现映射相同: " + m1.equals(hash));
        System.out.println("自身 equals: " + m1.equals(m1));
        hash.put("b", 2);
        System.out.println("映射不同: " + m1.equals(hash));
        System.out.println("与 null 比较: " + m1.equals(null));
        System.out.println("与非 Map 比较: " + m1.equals("a=1"));
        ModifiableMap<String, Integer> extra = new ModifiableMap<String, Integer>();
        extra.put("a", 1);
        System.out.println("size 不同: " + m1.equals(extra));

        section("hashCode");
        SimpleMap<String, Integer> h1 = new SimpleMap<String, Integer>();
        h1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
        h1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", 2));
        ModifiableMap<String, Integer> h2 = new ModifiableMap<String, Integer>();
        h2.put("b", 2);
        h2.put("a", 1);
        int manual = ("a".hashCode() ^ Integer.valueOf(1).hashCode())
                + ("b".hashCode() ^ Integer.valueOf(2).hashCode());
        System.out.println("hashCode: " + h1.hashCode());
        System.out.println("等于各条目 hashCode 之和: " + (h1.hashCode() == manual));
        System.out.println("equals 的两个 map 哈希相同: " + (h1.hashCode() == h2.hashCode()));

        section("toString");
        ModifiableMap<String, Object> ts = new ModifiableMap<String, Object>();
        System.out.println("空 map: " + ts.toString());
        ts.put("a", 1);
        ts.put("b", 2);
        System.out.println("有映射: " + ts.toString());
        ts.put("self", ts);
        ts.put(null, null);
        System.out.println("自引用与 null: " + ts.toString());

        section("clone");
        CloneableMap<String, StringBuilder> orig = new CloneableMap<String, StringBuilder>();
        StringBuilder shared = new StringBuilder("初始");
        orig.put("k", shared);
        Set<String> origKeys = orig.keySet();
        CloneableMap<String, StringBuilder> copy = orig.clone();
        System.out.println("clone 是新对象: " + (copy != orig));
        System.out.println("映射相同: " + copy.equals(orig));
        System.out.println("原 map 的视图缓存保留: " + (orig.keySet() == origKeys));
        System.out.println("clone 的视图是另一个实例: " + (copy.keySet() != origKeys));
        copy.get("k").append("!");
        System.out.println("键值本身未被克隆，共享同一个对象: " + orig.get("k"));
    }
}

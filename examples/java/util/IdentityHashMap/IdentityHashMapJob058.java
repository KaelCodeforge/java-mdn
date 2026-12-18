import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/** IdentityHashMap 的成员示例：按键的对象身份（==）而不是 equals 判等 */
public class IdentityHashMapJob058 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        IdentityHashMap<String, Integer> identity = new IdentityHashMap<String, Integer>();
        String k1 = new String("a");
        String k2 = new String("a");
        identity.put(k1, 1);
        System.out.println("get(同一引用): " + identity.get(k1));
        System.out.println("get(相等但不同引用): " + identity.get(k2));
        System.out.println("containsKey(相等但不同引用): " + identity.containsKey(k2));

        section("constructors");
        IdentityHashMap<String, String> empty = new IdentityHashMap<String, String>();
        System.out.println("构造器默认 size: " + empty.size());
        IdentityHashMap<String, String> sized = new IdentityHashMap<String, String>(64);
        System.out.println("指定期望容量 size: " + sized.size());
        Map<String, String> src = new HashMap<String, String>();
        src.put("k", "v");
        IdentityHashMap<String, String> copied = new IdentityHashMap<String, String>(src);
        System.out.println("从 Map 构造 size: " + copied.size());
        try {
            new IdentityHashMap<String, String>(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("负数容量抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            new IdentityHashMap<String, String>((Map<String, String>) null);
        } catch (NullPointerException e) {
            System.out.println("null map 抛: " + e.getClass().getSimpleName());
        }

        section("size");
        IdentityHashMap<String, String> m = new IdentityHashMap<String, String>();
        System.out.println("初始 size: " + m.size());
        String a = new String("a");
        m.put(a, "1");
        m.put(a, "2");
        System.out.println("同引用覆盖后 size: " + m.size());
        m.put(new String("a"), "3");
        System.out.println("放入相等但不同引用后 size: " + m.size());

        section("is-empty");
        IdentityHashMap<String, String> emptyMap = new IdentityHashMap<String, String>();
        System.out.println("新建 isEmpty: " + emptyMap.isEmpty());
        emptyMap.put("k", "v");
        System.out.println("放入后 isEmpty: " + emptyMap.isEmpty());
        emptyMap.clear();
        System.out.println("清空后 isEmpty: " + emptyMap.isEmpty());

        section("get");
        String key = new String("k");
        IdentityHashMap<String, String> g = new IdentityHashMap<String, String>();
        g.put(key, "value");
        System.out.println("同一引用 get: " + g.get(key));
        System.out.println("相等但不同引用 get: " + g.get(new String("k")));
        String nullValKey = new String("n");
        g.put(nullValKey, null);
        System.out.println("映射到 null 的 get: " + g.get(nullValKey));
        System.out.println("containsKey 区分是否有映射: " + g.containsKey(nullValKey));

        section("contains-key");
        String ck = new String("k");
        IdentityHashMap<String, String> ckMap = new IdentityHashMap<String, String>();
        ckMap.put(ck, "v");
        System.out.println("同一引用: " + ckMap.containsKey(ck));
        System.out.println("相等但不同引用: " + ckMap.containsKey(new String("k")));
        ckMap.put(null, "null-key");
        System.out.println("null 键: " + ckMap.containsKey(null));

        section("contains-value");
        String value = new String("v");
        IdentityHashMap<String, String> cv = new IdentityHashMap<String, String>();
        cv.put(new String("k"), value);
        System.out.println("同一引用值: " + cv.containsValue(value));
        System.out.println("相等但不同引用值: " + cv.containsValue(new String("v")));

        section("put");
        String p1 = new String("a");
        String p2 = new String("a");
        IdentityHashMap<String, String> putMap = new IdentityHashMap<String, String>();
        System.out.println("首次 put 返回: " + putMap.put(p1, "1"));
        System.out.println("同引用再 put 返回旧值: " + putMap.put(p1, "2"));
        System.out.println("相等但不同引用 put 返回: " + putMap.put(p2, "3"));
        System.out.println("size: " + putMap.size() + ", p1 -> " + putMap.get(p1) + ", p2 -> " + putMap.get(p2));

        section("put-all");
        String pk = new String("k");
        Map<String, String> source = new HashMap<String, String>();
        source.put(pk, "from-src");
        IdentityHashMap<String, String> target = new IdentityHashMap<String, String>();
        target.put(pk, "old");
        target.putAll(source);
        System.out.println("同引用键被覆盖: " + target.get(pk) + ", size: " + target.size());
        try {
            target.putAll(null);
        } catch (NullPointerException e) {
            System.out.println("null map 抛: " + e.getClass().getSimpleName());
        }

        section("remove");
        String rk = new String("k");
        IdentityHashMap<String, String> rm = new IdentityHashMap<String, String>();
        rm.put(rk, "v");
        System.out.println("remove 返回旧值: " + rm.remove(rk));
        System.out.println("再次 remove: " + rm.remove(rk));
        rm.put(rk, null);
        System.out.println("映射为 null 时 remove 返回: " + rm.remove(rk) + ", 之后 containsKey: " + rm.containsKey(rk));

        section("clear");
        IdentityHashMap<String, String> cl = new IdentityHashMap<String, String>();
        cl.put(new String("a"), "1");
        cl.put(new String("b"), "2");
        cl.clear();
        System.out.println("clear 后 size: " + cl.size() + ", isEmpty: " + cl.isEmpty());

        section("equals");
        String ek = new String("k");
        IdentityHashMap<String, String> ea = new IdentityHashMap<String, String>();
        IdentityHashMap<String, String> eb = new IdentityHashMap<String, String>();
        ea.put(ek, "v");
        eb.put(ek, "v");
        System.out.println("同一键值引用: " + ea.equals(eb));
        IdentityHashMap<String, String> ec = new IdentityHashMap<String, String>();
        ec.put(new String("k"), "v");
        System.out.println("相等但不同键引用: " + ea.equals(ec));
        System.out.println("自己和自己: " + ea.equals(ea));
        System.out.println("与 null: " + ea.equals(null));

        section("hash-code");
        String hk = new String("k");
        IdentityHashMap<String, String> ha = new IdentityHashMap<String, String>();
        ha.put(hk, "v");
        System.out.println("空 map hashCode: " + new IdentityHashMap<String, String>().hashCode());
        IdentityHashMap<String, String> hb = new IdentityHashMap<String, String>();
        hb.put(hk, "v");
        System.out.println("相同引用条目 hashCode 相等: " + (ha.hashCode() == hb.hashCode()));
        int sum = 0;
        for (Map.Entry<String, String> entry : ha.entrySet()) {
            sum += entry.hashCode();
        }
        System.out.println("等于 entrySet 各条目 hashCode 之和: " + (ha.hashCode() == sum));

        section("clone");
        String kk = new String("k");
        IdentityHashMap<String, String> original = new IdentityHashMap<String, String>();
        original.put(kk, "v");
        @SuppressWarnings("unchecked")
        IdentityHashMap<String, String> copy = (IdentityHashMap<String, String>) original.clone();
        System.out.println("拷贝内容相同: " + copy.get(kk));
        System.out.println("是另一个 map 对象: " + (copy != original));
        System.out.println("键引用未复制: " + (copy.keySet().iterator().next() == kk));
        copy.put(kk, "changed");
        System.out.println("修改拷贝不影响原 map: " + original.get(kk));

        section("key-set");
        String ks1 = new String("a");
        String ks2 = new String("a");
        IdentityHashMap<String, String> km = new IdentityHashMap<String, String>();
        km.put(ks1, "1");
        Set<String> keys = km.keySet();
        System.out.println("size: " + keys.size());
        System.out.println("contains 同一引用: " + keys.contains(ks1));
        System.out.println("contains 相等但不同引用: " + keys.contains(ks2));
        keys.remove(ks1);
        System.out.println("从视图 remove 后 map size: " + km.size());
        km.put(ks1, "1");
        km.put(new String("b"), "2");
        Iterator<String> it = km.keySet().iterator();
        it.next();
        it.remove();
        System.out.println("迭代器 remove 后 map size: " + km.size());
        try {
            km.keySet().add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("keySet 不支持 add: " + e.getClass().getSimpleName());
        }

        section("values");
        String v = new String("v");
        IdentityHashMap<String, String> vm = new IdentityHashMap<String, String>();
        vm.put(new String("k"), v);
        Collection<String> values = vm.values();
        System.out.println("size: " + values.size());
        System.out.println("contains 同一引用: " + values.contains(v));
        System.out.println("contains 相等但不同引用: " + values.contains(new String("v")));
        values.remove(v);
        System.out.println("从视图 remove 后 map isEmpty: " + vm.isEmpty());
        try {
            vm.values().add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("values 不支持 add: " + e.getClass().getSimpleName());
        }

        section("entry-set");
        String ek2 = new String("k");
        String ev2 = new String("v");
        IdentityHashMap<String, String> em = new IdentityHashMap<String, String>();
        em.put(ek2, ev2);
        Map.Entry<String, String> entry = em.entrySet().iterator().next();
        System.out.println("getKey 同一引用: " + (entry.getKey() == ek2) + ", getValue 同一引用: " + (entry.getValue() == ev2));
        System.out.println("entrySet size: " + em.entrySet().size());
        em.entrySet().remove(entry);
        System.out.println("remove 条目后 map isEmpty: " + em.isEmpty());
        try {
            em.entrySet().add(null);
        } catch (UnsupportedOperationException e) {
            System.out.println("entrySet 不支持 add: " + e.getClass().getSimpleName());
        }

        section("for-each");
        String f1 = new String("a");
        String f2 = new String("b");
        IdentityHashMap<String, Integer> fm = new IdentityHashMap<String, Integer>();
        fm.put(f1, 1);
        fm.put(f2, 2);
        Map<String, Integer> seen = new TreeMap<String, Integer>();
        fm.forEach((k, val) -> seen.put(k, val));
        System.out.println("forEach 收集结果: " + seen);
        try {
            fm.forEach(null);
        } catch (NullPointerException e) {
            System.out.println("action 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("replace-all");
        String ra1 = new String("a");
        String ra2 = new String("b");
        IdentityHashMap<String, Integer> ram = new IdentityHashMap<String, Integer>();
        ram.put(ra1, 1);
        ram.put(ra2, 2);
        ram.replaceAll((k, val) -> val * 10);
        System.out.println("乘 10 后 ra1 -> " + ram.get(ra1) + ", ra2 -> " + ram.get(ra2));
        ram.replaceAll((k, val) -> null);
        System.out.println("全改为 null 后 ra1 -> " + ram.get(ra1) + ", containsKey: " + ram.containsKey(ra1));
        try {
            ram.replaceAll(null);
        } catch (NullPointerException e) {
            System.out.println("function 为 null 抛: " + e.getClass().getSimpleName());
        }
    }
}

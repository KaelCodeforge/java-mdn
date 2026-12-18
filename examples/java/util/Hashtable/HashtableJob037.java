import java.util.Collection;
import java.util.Hashtable;

/** Hashtable 的 size / putIfAbsent / remove / replace / replaceAll / rehash / toString / values */
public class HashtableJob037 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class ExposedHashtable extends Hashtable<String, Integer> {
        void forceRehash() {
            rehash();
        }
    }

    public static void main(String[] args) {
        section("size-basic");
        Hashtable<String, Integer> sizes = new Hashtable<>();
        System.out.println("新建后 size：" + sizes.size());
        sizes.put("a", 1);
        sizes.put("b", 2);
        System.out.println("放两个键后 size：" + sizes.size());
        sizes.remove("a");
        System.out.println("删掉一个后 size：" + sizes.size());
        sizes.clear();
        System.out.println("清空后 size：" + sizes.size());

        section("putIfAbsent-basic");
        Hashtable<String, Integer> absent = new Hashtable<>();
        Integer first = absent.putIfAbsent("x", 10);
        System.out.println("键不存在时返回：" + first + "，存入后 get：" + absent.get("x"));
        Integer second = absent.putIfAbsent("x", 20);
        System.out.println("键已存在时返回旧值：" + second + "，get 仍是：" + absent.get("x"));

        section("putIfAbsent-null");
        Hashtable<String, Integer> absentNull = new Hashtable<>();
        try {
            absentNull.putIfAbsent("x", null);
        } catch (NullPointerException e) {
            System.out.println("值为 null 抛：" + e.getClass().getSimpleName());
        }
        try {
            absentNull.putIfAbsent(null, 1);
        } catch (NullPointerException e) {
            System.out.println("键为 null 抛：" + e.getClass().getSimpleName());
        }

        section("remove-basic");
        Hashtable<String, Integer> rem = new Hashtable<>();
        rem.put("a", 1);
        System.out.println("remove(Object) 返回被删的值：" + rem.remove("a"));
        System.out.println("再次删除不存在的键返回：" + rem.remove("a"));
        System.out.println("删除后 containsKey：" + rem.containsKey("a"));

        section("remove-key-value");
        Hashtable<String, Integer> rem2 = new Hashtable<>();
        rem2.put("a", 1);
        System.out.println("值与键不匹配返回：" + rem2.remove("a", 2) + "，仍在 map 里：" + rem2.containsKey("a"));
        System.out.println("值与键匹配返回：" + rem2.remove("a", 1) + "，还在吗：" + rem2.containsKey("a"));
        System.out.println("键不存在返回：" + rem2.remove("missing", 1));

        section("remove-null");
        Hashtable<String, Integer> remNull = new Hashtable<>();
        remNull.put("a", 1);
        try {
            remNull.remove(null);
        } catch (NullPointerException e) {
            System.out.println("remove(null) 抛：" + e.getClass().getSimpleName());
        }
        try {
            remNull.remove("a", null);
        } catch (NullPointerException e) {
            System.out.println("remove(key, null) 抛：" + e.getClass().getSimpleName() + "，a 仍存在：" + remNull.containsKey("a"));
        }

        section("replace-basic");
        Hashtable<String, Integer> rep = new Hashtable<>();
        rep.put("a", 1);
        System.out.println("replace(K, V) 返回旧值：" + rep.replace("a", 5) + "，新值：" + rep.get("a"));
        System.out.println("键不存在返回：" + rep.replace("missing", 9) + "，没有插入：" + rep.containsKey("missing"));

        section("replace-key-old-new");
        Hashtable<String, Integer> rep2 = new Hashtable<>();
        rep2.put("a", 1);
        System.out.println("旧值不匹配返回：" + rep2.replace("a", 2, 9) + "，值不变：" + rep2.get("a"));
        System.out.println("旧值匹配返回：" + rep2.replace("a", 1, 9) + "，值变为：" + rep2.get("a"));
        System.out.println("键不存在返回：" + rep2.replace("missing", 1, 2));

        section("replace-null");
        Hashtable<String, Integer> repNull = new Hashtable<>();
        repNull.put("a", 1);
        try {
            repNull.replace("a", null);
        } catch (NullPointerException e) {
            System.out.println("replace(K, null) 抛：" + e.getClass().getSimpleName());
        }
        try {
            repNull.replace("a", null, 2);
        } catch (NullPointerException e) {
            System.out.println("replace(K, null, V) 抛：" + e.getClass().getSimpleName());
        }
        try {
            repNull.replace("a", 1, null);
        } catch (NullPointerException e) {
            System.out.println("replace(K, V, null) 抛：" + e.getClass().getSimpleName() + "，值仍是：" + repNull.get("a"));
        }

        section("replaceAll-basic");
        Hashtable<String, Integer> all = new Hashtable<>();
        all.put("a", 1);
        all.put("b", 2);
        all.replaceAll((k, v) -> v * 10);
        System.out.println("a 变为：" + all.get("a") + "，b 变为：" + all.get("b"));
        try {
            all.replaceAll((k, v) -> null);
        } catch (NullPointerException e) {
            System.out.println("函数返回 null 抛：" + e.getClass().getSimpleName());
        }
        try {
            all.replaceAll(null);
        } catch (NullPointerException e) {
            System.out.println("函数为 null 抛：" + e.getClass().getSimpleName());
        }

        section("rehash-basic");
        ExposedHashtable table = new ExposedHashtable();
        table.put("a", 1);
        table.put("b", 2);
        table.put("c", 3);
        table.forceRehash();
        System.out.println("rehash 后 size：" + table.size() + "，a=" + table.get("a") + "，c=" + table.get("c"));
        ExposedHashtable empty = new ExposedHashtable();
        empty.forceRehash();
        System.out.println("空表 rehash 后 size：" + empty.size());

        section("toString-basic");
        Hashtable<String, Integer> str = new Hashtable<>();
        System.out.println("空表：" + str.toString());
        str.put("one", 1);
        System.out.println("单条目：" + str.toString());
        Hashtable<String, Object> self = new Hashtable<>();
        self.put("me", self);
        System.out.println("自引用：" + self.toString());

        section("values-basic");
        Hashtable<String, Integer> view = new Hashtable<>();
        view.put("a", 1);
        Collection<Integer> values = view.values();
        System.out.println("values 内容：" + values + "，contains(1)：" + values.contains(1));
        System.out.println("remove 视图里的值返回：" + values.remove(1) + "，map 里 a 还在吗：" + view.containsKey("a"));
        System.out.println("同一个视图实例：" + (view.values() == view.values()));

        section("values-unsupported");
        Hashtable<String, Integer> view2 = new Hashtable<>();
        view2.put("a", 1);
        try {
            view2.values().add(2);
        } catch (UnsupportedOperationException e) {
            System.out.println("add 抛：" + e.getClass().getSimpleName());
        }
        try {
            view2.values().addAll(java.util.Collections.singletonList(2));
        } catch (UnsupportedOperationException e) {
            System.out.println("addAll 抛：" + e.getClass().getSimpleName());
        }
        view2.values().clear();
        System.out.println("视图 clear 后 map size：" + view2.size());
    }
}

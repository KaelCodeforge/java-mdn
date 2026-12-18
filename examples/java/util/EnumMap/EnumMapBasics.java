import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class EnumMapBasics {

    enum Day { MON, TUE, WED, THU, FRI }
    enum Color { RED, GREEN }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    public static void main(String[] args) {
        section("overview");
        EnumMap<Day, String> plan = new EnumMap<Day, String>(Day.class);
        plan.put(Day.FRI, "发布");
        plan.put(Day.MON, "写代码");
        plan.put(Day.WED, "评审");
        System.out.println("size = " + plan.size());
        for (Map.Entry<Day, String> entry : plan.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println("get(MON) = " + plan.get(Day.MON));
        try {
            plan.put(null, "x");
        } catch (NullPointerException e) {
            System.out.println("put(null) 抛 " + e.getClass().getSimpleName());
        }

        section("constructors");
        EnumMap<Day, String> empty = new EnumMap<Day, String>(Day.class);
        System.out.println("按 keyType 新建, size = " + empty.size());
        EnumMap<Day, String> source = new EnumMap<Day, String>(Day.class);
        source.put(Day.MON, "写代码");
        EnumMap<Day, String> copied = new EnumMap<Day, String>(source);
        System.out.println("从 EnumMap 复制, size = " + copied.size() + ", get(MON) = " + copied.get(Day.MON));
        Map<Day, String> plain = new HashMap<Day, String>();
        plain.put(Day.MON, "写代码");
        plain.put(Day.TUE, "开会");
        EnumMap<Day, String> fromMap = new EnumMap<Day, String>(plain);
        System.out.println("从 Map 复制, size = " + fromMap.size() + ", get(TUE) = " + fromMap.get(Day.TUE));
        try {
            new EnumMap<Day, String>(new HashMap<Day, String>());
        } catch (IllegalArgumentException e) {
            System.out.println("空 Map 构造抛 " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            new EnumMap<Day, String>((Class<Day>) null);
        } catch (NullPointerException e) {
            System.out.println("keyType 为 null 抛 " + e.getClass().getSimpleName());
        }

        section("clear");
        EnumMap<Day, String> clearMap = new EnumMap<Day, String>(Day.class);
        clearMap.put(Day.MON, "写代码");
        clearMap.put(Day.TUE, "开会");
        System.out.println("clear 前 size = " + clearMap.size());
        clearMap.clear();
        System.out.println("clear 后 size = " + clearMap.size());
        System.out.println("clear 后 get(MON) = " + clearMap.get(Day.MON));

        section("clone");
        EnumMap<Day, StringBuilder> original = new EnumMap<Day, StringBuilder>(Day.class);
        StringBuilder note = new StringBuilder("初稿");
        original.put(Day.MON, note);
        EnumMap<Day, StringBuilder> copy = original.clone();
        System.out.println("内容相等 = " + copy.equals(original) + ", 是不是同一个对象 = " + (copy == original));
        System.out.println("值对象共享同一实例 = " + (copy.get(Day.MON) == note));
        copy.put(Day.TUE, new StringBuilder("新增"));
        System.out.println("改副本后 original.size = " + original.size() + ", copy.size = " + copy.size());

        section("containsKey-basic");
        EnumMap<Day, String> ck = new EnumMap<Day, String>(Day.class);
        ck.put(Day.MON, "写代码");
        ck.put(Day.TUE, null);
        System.out.println("MON 有映射 = " + ck.containsKey(Day.MON));
        System.out.println("TUE 映射到 null 也算有 = " + ck.containsKey(Day.TUE));
        System.out.println("WED 没有映射 = " + ck.containsKey(Day.WED));
        System.out.println("null 键 = " + ck.containsKey(null));
        System.out.println("别的枚举类型 = " + ck.containsKey(Color.RED));

        section("containsValue-basic");
        EnumMap<Day, String> cv = new EnumMap<Day, String>(Day.class);
        cv.put(Day.MON, "写代码");
        cv.put(Day.TUE, null);
        System.out.println("包含 写代码 = " + cv.containsValue("写代码"));
        System.out.println("包含 开会 = " + cv.containsValue("开会"));
        System.out.println("包含 null = " + cv.containsValue(null));

        section("entrySet-order");
        EnumMap<Day, String> es = new EnumMap<Day, String>(Day.class);
        es.put(Day.FRI, "发布");
        es.put(Day.MON, "写代码");
        es.put(Day.WED, "评审");
        for (Map.Entry<Day, String> entry : es.entrySet()) {
            System.out.println("条目 " + entry.getKey() + " = " + entry.getValue());
        }
        Map.Entry<Day, String> first = es.entrySet().iterator().next();
        first.setValue("新计划");
        System.out.println("通过条目改值后 get(MON) = " + es.get(Day.MON));
        es.entrySet().remove(first);
        System.out.println("删除条目后 size = " + es.entrySet().size() + ", containsKey(MON) = " + es.containsKey(Day.MON));

        section("equals-basic");
        EnumMap<Day, String> a = new EnumMap<Day, String>(Day.class);
        a.put(Day.MON, "写代码");
        EnumMap<Day, String> b = new EnumMap<Day, String>(Day.class);
        b.put(Day.MON, "写代码");
        Map<Day, String> hashMap = new HashMap<Day, String>();
        hashMap.put(Day.MON, "写代码");
        System.out.println("a.equals(b) = " + a.equals(b));
        System.out.println("a.equals(hashMap) = " + a.equals(hashMap));
        b.put(Day.MON, "开会");
        System.out.println("值不同后 a.equals(b) = " + a.equals(b));
        System.out.println("a.equals(null) = " + a.equals(null));
        System.out.println("a.equals(\"不是 map\") = " + a.equals("不是 map"));
        EnumMap<Color, String> emptyColor = new EnumMap<Color, String>(Color.class);
        EnumMap<Day, String> emptyDay = new EnumMap<Day, String>(Day.class);
        System.out.println("不同类型的空 EnumMap 相等 = " + emptyColor.equals(emptyDay));

        section("get-basic");
        EnumMap<Day, String> g = new EnumMap<Day, String>(Day.class);
        g.put(Day.MON, "写代码");
        g.put(Day.TUE, null);
        System.out.println("get(MON) = " + g.get(Day.MON));
        System.out.println("未映射的 get(WED) = " + g.get(Day.WED));
        System.out.println("映射到 null 的 get(TUE) = " + g.get(Day.TUE));
        System.out.println("null 键的 get = " + g.get(null));
        System.out.println("别的枚举类型的 get = " + g.get(Color.RED));
        System.out.println("用 containsKey 区分 TUE 与 WED = " + g.containsKey(Day.TUE) + " / " + g.containsKey(Day.WED));

        section("hashCode-basic");
        EnumMap<Day, String> h1 = new EnumMap<Day, String>(Day.class);
        h1.put(Day.MON, "写代码");
        EnumMap<Day, String> h2 = new EnumMap<Day, String>(Day.class);
        h2.put(Day.MON, "写代码");
        System.out.println("相等的 map 哈希相同 = " + (h1.hashCode() == h2.hashCode()));
        System.out.println("空 map 的哈希 = " + new EnumMap<Day, String>(Day.class).hashCode());
        h1.put(Day.TUE, "开会");
        int expected = (Day.MON.hashCode() ^ "写代码".hashCode()) + (Day.TUE.hashCode() ^ "开会".hashCode());
        System.out.println("等于各条目键值哈希异或之和 = " + (h1.hashCode() == expected));

        section("keySet-basic");
        EnumMap<Day, String> ks = new EnumMap<Day, String>(Day.class);
        ks.put(Day.FRI, "发布");
        ks.put(Day.MON, "写代码");
        ks.put(Day.WED, "评审");
        System.out.println("keySet = " + ks.keySet());
        ks.keySet().remove(Day.WED);
        System.out.println("从 keySet 删 WED 后 containsKey(WED) = " + ks.containsKey(Day.WED));
        System.out.println("删后 keySet = " + ks.keySet());
        try {
            ks.keySet().add(Day.THU);
        } catch (UnsupportedOperationException e) {
            System.out.println("keySet 不支持 add: " + e.getClass().getSimpleName());
        }

        section("put-basic");
        EnumMap<Day, String> p = new EnumMap<Day, String>(Day.class);
        System.out.println("首次 put 返回 = " + p.put(Day.MON, "写代码"));
        System.out.println("覆盖 put 返回旧值 = " + p.put(Day.MON, "开会"));
        System.out.println("值可以为 null, 返回 = " + p.put(Day.TUE, null));
        System.out.println("覆盖 null 值返回 = " + p.put(Day.TUE, "评审"));
        try {
            p.put(null, "x");
        } catch (NullPointerException e) {
            System.out.println("null 键抛 " + e.getClass().getSimpleName());
        }
        try {
            Map raw = p;
            raw.put(Color.RED, "x");
        } catch (ClassCastException e) {
            System.out.println("别的枚举类型抛 " + e.getClass().getSimpleName());
        }

        section("putAll-basic");
        EnumMap<Day, String> target = new EnumMap<Day, String>(Day.class);
        target.put(Day.MON, "旧值");
        Map<Day, String> src = new HashMap<Day, String>();
        src.put(Day.MON, "新值");
        src.put(Day.TUE, "开会");
        target.putAll(src);
        System.out.println("MON = " + target.get(Day.MON) + ", TUE = " + target.get(Day.TUE) + ", size = " + target.size());
        Map<Color, String> otherColor = new EnumMap<Color, String>(Color.class);
        otherColor.put(Color.RED, "红");
        try {
            Map rawTarget = target;
            rawTarget.putAll(otherColor);
        } catch (ClassCastException e) {
            System.out.println("键类型不同的非空 EnumMap 抛 " + e.getClass().getSimpleName());
        }
        Map<Color, String> emptyOtherColor = new EnumMap<Color, String>(Color.class);
        Map rawTarget2 = target;
        rawTarget2.putAll(emptyOtherColor);
        System.out.println("键类型不同的空 EnumMap 无操作, size = " + target.size());
        try {
            Map rawTarget3 = target;
            rawTarget3.putAll(null);
        } catch (NullPointerException e) {
            System.out.println("null map 抛 " + e.getClass().getSimpleName());
        }

        section("remove-basic");
        EnumMap<Day, String> r = new EnumMap<Day, String>(Day.class);
        r.put(Day.MON, "写代码");
        r.put(Day.TUE, null);
        System.out.println("remove(MON) 返回 = " + r.remove(Day.MON));
        System.out.println("MON 已删除 = " + !r.containsKey(Day.MON));
        System.out.println("remove(WED) 不存在返回 = " + r.remove(Day.WED));
        System.out.println("remove(TUE) 映射到 null 返回 = " + r.remove(Day.TUE) + ", 删后 containsKey(TUE) = " + r.containsKey(Day.TUE));
        System.out.println("remove(null) = " + r.remove(null));
        System.out.println("remove(别的枚举类型) = " + r.remove(Color.RED));

        section("size-basic");
        EnumMap<Day, Integer> s = new EnumMap<Day, Integer>(Day.class);
        System.out.println("初始 size = " + s.size());
        s.put(Day.MON, 1);
        s.put(Day.TUE, 2);
        System.out.println("放两个键后 size = " + s.size());
        s.put(Day.MON, 100);
        System.out.println("覆盖已有键后 size = " + s.size());
        s.remove(Day.TUE);
        System.out.println("删除一个键后 size = " + s.size());
        s.clear();
        System.out.println("clear 后 size = " + s.size());

        section("values-basic");
        EnumMap<Day, String> v = new EnumMap<Day, String>(Day.class);
        v.put(Day.FRI, "发布");
        v.put(Day.MON, "写代码");
        v.put(Day.WED, "评审");
        System.out.println("values = " + v.values());
        v.values().remove("写代码");
        System.out.println("从 values 删 写代码 后 containsKey(MON) = " + v.containsKey(Day.MON));
        System.out.println("删后 values = " + v.values());
    }
}

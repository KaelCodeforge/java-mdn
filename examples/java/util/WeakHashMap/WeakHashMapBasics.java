import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/**
 * WeakHashMap 的常用操作：构造、增删改查、三种视图、forEach / replaceAll。
 * 示例里的键都是字符串字面量（始终被常量池强引用），所以条目不会被回收，输出确定。
 */
public class WeakHashMapBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void secOverview() {
        section("WeakHashMap-overview");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        String key = new String("甲");
        map.put(key, 1);
        System.out.println("键还被强引用时 get: " + map.get(key) + "，size: " + map.size());
        map.put(null, 0);
        System.out.println("支持 null 键: " + map.get(null));
        System.out.println("三种视图的 size: " + map.keySet().size() + "/" + map.values().size() + "/" + map.entrySet().size());
    }

    static void secDefaultConstructor() {
        section("constructors-default");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        System.out.println("默认构造后 put，get(甲): " + map.get("甲") + "，size: " + map.size());
    }

    static void secCapacityConstructor() {
        section("constructors-capacity");
        WeakHashMap<String, Integer> byCapacity = new WeakHashMap<String, Integer>(64);
        byCapacity.put("甲", 1);
        WeakHashMap<String, Integer> byBoth = new WeakHashMap<String, Integer>(32, 0.5f);
        byBoth.put("乙", 2);
        System.out.println("指定初始容量: " + byCapacity.get("甲"));
        System.out.println("指定容量与负载因子: " + byBoth.get("乙"));
    }

    static void secIllegalConstructor() {
        section("constructors-illegal");
        try {
            new WeakHashMap<String, Integer>(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("负容量抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new WeakHashMap<String, Integer>(16, 0.0f);
        } catch (IllegalArgumentException e) {
            System.out.println("负载因子为 0 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
        try {
            new WeakHashMap<String, Integer>(16, Float.NaN);
        } catch (IllegalArgumentException e) {
            System.out.println("负载因子为 NaN 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
        }
    }

    static void secCopyConstructor() {
        section("constructors-copy");
        Map<String, Integer> source = new WeakHashMap<String, Integer>();
        source.put("甲", 1);
        source.put("乙", 2);
        WeakHashMap<String, Integer> copy = new WeakHashMap<String, Integer>(source);
        System.out.println("复制后 size: " + copy.size() + "，get(甲): " + copy.get("甲"));
        copy.put("丙", 3);
        System.out.println("改副本不影响原 map: " + source.containsKey("丙"));
        try {
            new WeakHashMap<String, Integer>((Map<String, Integer>) null);
        } catch (NullPointerException e) {
            System.out.println("map 为 null 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secClear() {
        section("clear");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        map.clear();
        System.out.println("clear 后 size: " + map.size() + "，isEmpty: " + map.isEmpty() + "，get(甲): " + map.get("甲"));
    }

    static void secContainsKey() {
        section("containsKey");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put(null, 0);
        System.out.println("containsKey(甲): " + map.containsKey("甲"));
        System.out.println("containsKey(丙): " + map.containsKey("丙"));
        System.out.println("containsKey(null): " + map.containsKey(null));
        map.remove(null);
        System.out.println("移除 null 键后 containsKey(null): " + map.containsKey(null));
    }

    static void secContainsValue() {
        section("containsValue");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", null);
        System.out.println("containsValue(1): " + map.containsValue(1));
        System.out.println("containsValue(2): " + map.containsValue(2));
        System.out.println("存在显式 null 值时 containsValue(null): " + map.containsValue(null));
        map.remove("乙");
        System.out.println("移除后 containsValue(null): " + map.containsValue(null));
    }

    static void secEntrySetView() {
        section("entrySet-view");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        System.out.println("entrySet size: " + entries.size());
        Map.Entry<String, Integer> entry = entries.iterator().next();
        System.out.println("单项 key=" + entry.getKey() + ", value=" + entry.getValue());
        System.out.println("setValue 返回旧值: " + entry.setValue(10) + "，map.get(甲): " + map.get("甲"));
        map.put("乙", 2);
        System.out.println("map 新增后 entrySet.size: " + entries.size());
    }

    static void secEntrySetRemove() {
        section("entrySet-remove");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
        Map.Entry<String, Integer> first = it.next();
        String removedKey = first.getKey();
        it.remove();
        System.out.println("迭代器移除一个后 size: " + map.size() + "，该键还在吗: " + map.containsKey(removedKey));
    }

    static void secEntrySetAddUnsupported() {
        section("entrySet-add-unsupported");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        try {
            map.entrySet().add(new AbstractMap.SimpleEntry<String, Integer>("乙", 2));
        } catch (UnsupportedOperationException e) {
            System.out.println("entrySet().add 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secForEachBasic() {
        section("forEach-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        map.put("丙", null);
        final List<String> seen = new ArrayList<String>();
        map.forEach((key, value) -> seen.add(key + "=" + value));
        Collections.sort(seen);
        System.out.println("遍历结果（已排序）: " + seen);
    }

    static void secForEachNull() {
        section("forEach-null");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        try {
            map.forEach(null);
        } catch (NullPointerException e) {
            System.out.println("action 为 null 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secForEachException() {
        section("forEach-exception");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        try {
            map.forEach((key, value) -> {
                throw new IllegalStateException("动作出错: " + key);
            });
        } catch (IllegalStateException e) {
            System.out.println("action 抛出的异常原样传出: " + e.getMessage());
        }
    }

    static void secForEachCme() {
        section("forEach-cme");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        try {
            map.forEach((key, value) -> map.remove("甲"));
        } catch (ConcurrentModificationException e) {
            System.out.println("遍历中结构性修改抛: " + e.getClass().getSimpleName());
        }
    }

    static void secGet() {
        section("get-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put(null, 99);
        map.put("空", null);
        System.out.println("get(甲): " + map.get("甲"));
        System.out.println("get(丙): " + map.get("丙"));
        System.out.println("get(null): " + map.get(null));
        System.out.println("get(空): " + map.get("空") + "，但 containsKey(空): " + map.containsKey("空"));
    }

    static void secIsEmpty() {
        section("isEmpty");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        System.out.println("新建 isEmpty: " + map.isEmpty());
        map.put("甲", 1);
        System.out.println("放入后 isEmpty: " + map.isEmpty());
        map.clear();
        System.out.println("清空后 isEmpty: " + map.isEmpty());
    }

    static void secKeySetView() {
        section("keySet-view");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        Set<String> keys = map.keySet();
        System.out.println("keySet size: " + keys.size() + "，contains(甲): " + keys.contains("甲"));
        System.out.println("keySet.remove(甲) 返回: " + keys.remove("甲") + "，map.containsKey(甲): " + map.containsKey("甲"));
        map.put("丙", 3);
        System.out.println("map 新增后 keys.contains(丙): " + keys.contains("丙"));
        try {
            keys.add("丁");
        } catch (UnsupportedOperationException e) {
            System.out.println("keySet.add 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secPut() {
        section("put-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        System.out.println("首次 put 返回: " + map.put("甲", 1));
        System.out.println("覆盖 put 返回旧值: " + map.put("甲", 2) + "，新值: " + map.get("甲"));
        System.out.println("put(null, 0) 返回: " + map.put(null, 0) + "，get(null): " + map.get(null));
        map.put("空", null);
        System.out.println("把 null 值覆盖成 5，put 返回: " + map.put("空", 5));
    }

    static void secPutAll() {
        section("putAll-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        Map<String, Integer> other = new WeakHashMap<String, Integer>();
        other.put("甲", 9);
        other.put("乙", 2);
        map.putAll(other);
        System.out.println("putAll 后 size: " + map.size() + "，get(甲): " + map.get("甲") + "，get(乙): " + map.get("乙"));
        map.putAll(Collections.<String, Integer>emptyMap());
        System.out.println("合并空 map 后 size: " + map.size());
        try {
            map.putAll(null);
        } catch (NullPointerException e) {
            System.out.println("map 为 null 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secRemove() {
        section("remove-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("空", null);
        map.put(null, 0);
        System.out.println("remove(甲) 返回: " + map.remove("甲") + "，containsKey(甲): " + map.containsKey("甲"));
        System.out.println("再 remove(甲) 返回: " + map.remove("甲"));
        System.out.println("remove(空) 返回: " + map.remove("空") + "，containsKey(空): " + map.containsKey("空"));
        System.out.println("remove(null) 返回: " + map.remove(null) + "，size: " + map.size());
    }

    static void secReplaceAllBasic() {
        section("replaceAll-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        map.replaceAll((key, value) -> value * 10);
        System.out.println("replaceAll 后 get(甲): " + map.get("甲") + "，get(乙): " + map.get("乙"));
        map.replaceAll((key, value) -> null);
        System.out.println("函数返回 null 后 containsKey(甲): " + map.containsKey("甲") + "，get(甲): " + map.get("甲"));
    }

    static void secReplaceAllNull() {
        section("replaceAll-null");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        try {
            map.replaceAll(null);
        } catch (NullPointerException e) {
            System.out.println("function 为 null 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secReplaceAllException() {
        section("replaceAll-exception");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        try {
            map.replaceAll((key, value) -> {
                throw new IllegalStateException("函数出错: " + key);
            });
        } catch (IllegalStateException e) {
            System.out.println("function 抛出的异常原样传出: " + e.getMessage());
        }
    }

    static void secReplaceAllCme() {
        section("replaceAll-cme");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        try {
            map.replaceAll((key, value) -> {
                map.remove("乙");
                return value + 1;
            });
        } catch (ConcurrentModificationException e) {
            System.out.println("函数里结构性修改抛: " + e.getClass().getSimpleName());
        }
    }

    static void secSize() {
        section("size-basic");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        System.out.println("新建 size: " + map.size());
        map.put("甲", 1);
        map.put("乙", 2);
        map.put("甲", 3);
        System.out.println("两个键、覆盖一次后 size: " + map.size());
        map.remove("甲");
        System.out.println("删一个后 size: " + map.size());
        map.clear();
        System.out.println("清空后 size: " + map.size());
    }

    static void secValuesView() {
        section("values-view");
        WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
        map.put("甲", 1);
        map.put("乙", 2);
        Collection<Integer> values = map.values();
        System.out.println("values size: " + values.size() + "，contains(1): " + values.contains(1));
        map.put("丙", 3);
        System.out.println("map 新增后 values.contains(3): " + values.contains(3));
        System.out.println("values.remove(1) 返回: " + values.remove(1) + "，map.containsKey(甲): " + map.containsKey("甲"));
        try {
            values.add(9);
        } catch (UnsupportedOperationException e) {
            System.out.println("values.add 抛: " + e.getClass().getSimpleName());
        }
        map.put("空", null);
        System.out.println("显式 null 值时 values.contains(null): " + values.contains(null));
        List<Integer> sorted = new ArrayList<Integer>();
        for (Integer v : values) {
            if (v != null) {
                sorted.add(v);
            }
        }
        Collections.sort(sorted);
        System.out.println("非 null 值排序: " + sorted);
    }

    public static void main(String[] args) {
        secOverview();
        secDefaultConstructor();
        secCapacityConstructor();
        secIllegalConstructor();
        secCopyConstructor();
        secClear();
        secContainsKey();
        secContainsValue();
        secEntrySetView();
        secEntrySetRemove();
        secEntrySetAddUnsupported();
        secForEachBasic();
        secForEachNull();
        secForEachException();
        secForEachCme();
        secGet();
        secIsEmpty();
        secKeySetView();
        secPut();
        secPutAll();
        secRemove();
        secReplaceAllBasic();
        secReplaceAllNull();
        secReplaceAllException();
        secReplaceAllCme();
        secSize();
        secValuesView();
    }
}

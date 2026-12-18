import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NoSuchElementException;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.TreeMap;

/** TreeMap 的末尾、导航、增删改与范围视图：lastKey / lowerEntry / lowerKey /
 *  navigableKeySet / pollFirstEntry / pollLastEntry / put / putAll / remove /
 *  replace / replaceAll / size / subMap / tailMap / values */
public class TreeMapNavigable {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        section("lastKey-basic");
        TreeMap<String, Integer> lastMap = new TreeMap<String, Integer>();
        lastMap.put("apple", 1);
        lastMap.put("cherry", 3);
        lastMap.put("banana", 2);
        System.out.println("lastKey -> " + lastMap.lastKey());
        System.out.println("按 key 排序后的全部键 -> " + lastMap.keySet());

        section("lastKey-empty");
        try {
            new TreeMap<String, Integer>().lastKey();
        } catch (NoSuchElementException ex) {
            System.out.println("空 map 调 lastKey -> " + ex.getClass().getName());
        }

        section("lowerEntry-basic");
        TreeMap<Integer, String> lowerMap = new TreeMap<Integer, String>();
        lowerMap.put(10, "ten");
        lowerMap.put(20, "twenty");
        lowerMap.put(30, "thirty");
        System.out.println("lowerEntry(25) -> " + lowerMap.lowerEntry(25));
        System.out.println("lowerEntry(20) 严格小于，不含 20 本身 -> " + lowerMap.lowerEntry(20));
        System.out.println("lowerEntry(10) 前面没有更小的 -> " + lowerMap.lowerEntry(10));

        section("lowerEntry-exception");
        TreeMap<String, Integer> lowerExMap = new TreeMap<String, Integer>();
        lowerExMap.put("b", 2);
        try {
            lowerExMap.lowerEntry(null);
        } catch (NullPointerException ex) {
            System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) lowerExMap).lowerEntry(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
        }

        section("lowerKey-basic");
        TreeMap<Integer, String> lowerKeyMap = new TreeMap<Integer, String>();
        lowerKeyMap.put(10, "ten");
        lowerKeyMap.put(20, "twenty");
        lowerKeyMap.put(30, "thirty");
        System.out.println("lowerKey(25) -> " + lowerKeyMap.lowerKey(25));
        System.out.println("lowerKey(20) -> " + lowerKeyMap.lowerKey(20));
        System.out.println("lowerKey(10) -> " + lowerKeyMap.lowerKey(10));

        section("lowerKey-exception");
        TreeMap<String, Integer> lowerKeyExMap = new TreeMap<String, Integer>();
        lowerKeyExMap.put("b", 2);
        try {
            lowerKeyExMap.lowerKey(null);
        } catch (NullPointerException ex) {
            System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) lowerKeyExMap).lowerKey(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
        }

        section("navigableKeySet-basic");
        TreeMap<String, Integer> keyMap = new TreeMap<String, Integer>();
        keyMap.put("b", 2);
        keyMap.put("a", 1);
        keyMap.put("c", 3);
        NavigableSet<String> keys = keyMap.navigableKeySet();
        System.out.println("keySet -> " + keys);
        System.out.println("first/last -> " + keys.first() + "/" + keys.last());
        System.out.println("lower/higher(c) -> " + keys.lower("c") + "/" + keys.higher("c"));
        System.out.println("descendingIterator 第一个 -> " + keys.descendingIterator().next());
        keys.remove("b");
        System.out.println("从 set 删掉 b 后，map 也变了 -> " + keyMap);

        section("navigableKeySet-unmodifiable-add");
        TreeMap<String, Integer> addMap = new TreeMap<String, Integer>();
        addMap.put("a", 1);
        try {
            addMap.navigableKeySet().add("z");
        } catch (UnsupportedOperationException ex) {
            System.out.println("视图不支持 add -> " + ex.getClass().getName());
        }

        section("pollFirstEntry-basic");
        TreeMap<String, Integer> pollFirstMap = new TreeMap<String, Integer>();
        pollFirstMap.put("b", 2);
        pollFirstMap.put("a", 1);
        pollFirstMap.put("c", 3);
        Map.Entry<String, Integer> firstPolled = pollFirstMap.pollFirstEntry();
        System.out.println("pollFirstEntry -> " + firstPolled + "，剩余 " + pollFirstMap);
        System.out.println("再 poll 一次 -> " + pollFirstMap.pollFirstEntry() + "，剩余 " + pollFirstMap);

        section("pollFirstEntry-empty");
        System.out.println("空 map pollFirstEntry -> " + new TreeMap<String, Integer>().pollFirstEntry());

        section("pollLastEntry-basic");
        TreeMap<String, Integer> pollLastMap = new TreeMap<String, Integer>();
        pollLastMap.put("b", 2);
        pollLastMap.put("a", 1);
        pollLastMap.put("c", 3);
        Map.Entry<String, Integer> lastPolled = pollLastMap.pollLastEntry();
        System.out.println("pollLastEntry -> " + lastPolled + "，剩余 " + pollLastMap);
        System.out.println("再 poll 一次 -> " + pollLastMap.pollLastEntry() + "，剩余 " + pollLastMap);

        section("pollLastEntry-empty");
        System.out.println("空 map pollLastEntry -> " + new TreeMap<String, Integer>().pollLastEntry());

        section("put-basic");
        TreeMap<String, Integer> putMap = new TreeMap<String, Integer>();
        System.out.println("put 新 key 返回 -> " + putMap.put("b", 2));
        putMap.put("a", 1);
        System.out.println("put 已存在 key 返回旧值 -> " + putMap.put("b", 20));
        System.out.println("put 后 -> " + putMap + "，size=" + putMap.size());

        section("put-null-value");
        TreeMap<String, Integer> nullValueMap = new TreeMap<String, Integer>();
        System.out.println("首次 put null 值返回 -> " + nullValueMap.put("a", null));
        System.out.println("containsKey(a) -> " + nullValueMap.containsKey("a") + "，get(a) -> " + nullValueMap.get("a"));
        System.out.println("再 put 非空值 -> " + nullValueMap.put("a", 1));

        section("put-exception");
        TreeMap<String, Integer> putExMap = new TreeMap<String, Integer>();
        putExMap.put("b", 2);
        try {
            putExMap.put(null, 9);
        } catch (NullPointerException ex) {
            System.out.println("自然排序传 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) putExMap).put(Integer.valueOf(1), 9);
        } catch (ClassCastException ex) {
            System.out.println("key 类型不可比较 -> " + ex.getClass().getName());
        }
        TreeMap<String, Integer> nullsFirst = new TreeMap<String, Integer>(Comparator.nullsFirst(Comparator.<String>naturalOrder()));
        System.out.println("comparator 允许 null 时 put(null, 0) 返回 -> " + nullsFirst.put(null, 0));
        System.out.println("允许 null 的 map -> " + nullsFirst);

        section("putAll-basic");
        Map<String, Integer> source = new HashMap<String, Integer>();
        source.put("b", 2);
        source.put("a", 1);
        TreeMap<String, Integer> putAllMap = new TreeMap<String, Integer>();
        putAllMap.put("b", 99);
        putAllMap.putAll(source);
        System.out.println("putAll 后按 key 排序，已有 b 被覆盖 -> " + putAllMap);
        TreeMap<String, Integer> fromSorted = new TreeMap<String, Integer>();
        fromSorted.putAll(putAllMap);
        System.out.println("putAll 一个 SortedMap -> " + fromSorted);

        section("putAll-exception");
        TreeMap<String, Integer> putAllExMap = new TreeMap<String, Integer>();
        try {
            putAllExMap.putAll(null);
        } catch (NullPointerException ex) {
            System.out.println("putAll(null) -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        Map<String, Integer> nullKeySource = new HashMap<String, Integer>();
        nullKeySource.put(null, 1);
        try {
            putAllExMap.putAll(nullKeySource);
        } catch (NullPointerException ex) {
            System.out.println("来源含 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("remove-basic");
        TreeMap<String, Integer> removeMap = new TreeMap<String, Integer>();
        removeMap.put("a", 1);
        removeMap.put("b", 2);
        System.out.println("remove 存在的 key 返回旧值 -> " + removeMap.remove("a") + "，剩余 " + removeMap);
        System.out.println("remove 不存在的 key 返回 -> " + removeMap.remove("a"));

        section("remove-exception");
        TreeMap<String, Integer> removeExMap = new TreeMap<String, Integer>();
        removeExMap.put("b", 2);
        try {
            removeExMap.remove(null);
        } catch (NullPointerException ex) {
            System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) removeExMap).remove(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
        }

        section("replace-basic");
        TreeMap<String, Integer> replaceMap = new TreeMap<String, Integer>();
        replaceMap.put("a", 1);
        replaceMap.put("b", 2);
        System.out.println("两参 replace 已存在 key 返回旧值 -> " + replaceMap.replace("a", 10) + "，结果 " + replaceMap);
        System.out.println("两参 replace 不存在的 key 返回 -> " + replaceMap.replace("z", 26) + "，仍然没有 z -> " + replaceMap);

        section("replace-old-basic");
        TreeMap<String, Integer> replaceOldMap = new TreeMap<String, Integer>();
        replaceOldMap.put("a", 1);
        replaceOldMap.put("b", 2);
        System.out.println("oldValue 匹配 -> " + replaceOldMap.replace("a", 1, 10) + "，结果 " + replaceOldMap);
        System.out.println("oldValue 不匹配 -> " + replaceOldMap.replace("b", 99, 20) + "，b 仍是 " + replaceOldMap.get("b"));
        System.out.println("key 不存在 -> " + replaceOldMap.replace("z", null, 26));

        section("replace-exception");
        TreeMap<String, Integer> replaceExMap = new TreeMap<String, Integer>();
        replaceExMap.put("b", 2);
        try {
            replaceExMap.replace(null, 9);
        } catch (NullPointerException ex) {
            System.out.println("两参 replace 传 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            replaceExMap.replace(null, 2, 9);
        } catch (NullPointerException ex) {
            System.out.println("三参 replace 传 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) replaceExMap).replace(Integer.valueOf(1), 9);
        } catch (ClassCastException ex) {
            System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
        }

        section("replaceAll-basic");
        TreeMap<String, Integer> replaceAllMap = new TreeMap<String, Integer>();
        replaceAllMap.put("b", 2);
        replaceAllMap.put("a", 1);
        replaceAllMap.replaceAll((key, value) -> value * 10 + key.length());
        System.out.println("每个值变成 value * 10 + key.length() -> " + replaceAllMap);

        section("replaceAll-exception");
        TreeMap<String, Integer> replaceAllExMap = new TreeMap<String, Integer>();
        replaceAllExMap.put("a", 1);
        try {
            replaceAllExMap.replaceAll(null);
        } catch (NullPointerException ex) {
            System.out.println("function 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            replaceAllExMap.replaceAll((key, value) -> {
                throw new IllegalStateException("boom at " + key);
            });
        } catch (IllegalStateException ex) {
            System.out.println("函数抛出的异常原样传出 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("size-basic");
        TreeMap<String, Integer> sizeMap = new TreeMap<String, Integer>();
        System.out.println("新建时 size -> " + sizeMap.size());
        sizeMap.put("a", 1);
        sizeMap.put("b", 2);
        sizeMap.put("a", 3);
        System.out.println("put 三次（其中一次覆盖已有 key）后 size -> " + sizeMap.size());
        sizeMap.remove("b");
        System.out.println("remove 一个后 size -> " + sizeMap.size());

        section("subMap-basic");
        TreeMap<Integer, String> subMapBasic = new TreeMap<Integer, String>();
        for (int i = 1; i <= 5; i++) {
            subMapBasic.put(i, "v" + i);
        }
        SortedMap<Integer, String> sub23 = subMapBasic.subMap(2, 4);
        System.out.println("subMap(2, 4) 含头不含尾 -> " + sub23);
        System.out.println("subMap 是视图，原 map 加了 3 也看得到 -> " + sub23.containsKey(3));
        sub23.put(3, "changed");
        System.out.println("改视图也改回原 map -> " + subMapBasic);

        section("subMap-inclusive");
        TreeMap<Integer, String> subMapInc = new TreeMap<Integer, String>();
        for (int i = 1; i <= 5; i++) {
            subMapInc.put(i, "v" + i);
        }
        System.out.println("subMap(2, false, 4, true) -> " + subMapInc.subMap(2, false, 4, true));
        System.out.println("subMap(2, true, 4, true) -> " + subMapInc.subMap(2, true, 4, true));
        System.out.println("端点相等且都包含 -> " + subMapInc.subMap(3, true, 3, true));
        System.out.println("端点相等但左开 -> " + subMapInc.subMap(3, false, 3, true));

        section("subMap-exception");
        TreeMap<Integer, String> subMapEx = new TreeMap<Integer, String>();
        for (int i = 1; i <= 5; i++) {
            subMapEx.put(i, "v" + i);
        }
        try {
            subMapEx.subMap(4, 2);
        } catch (IllegalArgumentException ex) {
            System.out.println("fromKey > toKey -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            subMapEx.subMap(null, 2);
        } catch (NullPointerException ex) {
            System.out.println("自然排序传 null 端点 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) subMapEx).subMap(Integer.valueOf(1), "x");
        } catch (ClassCastException ex) {
            System.out.println("端点类型不可比较 -> " + ex.getClass().getName());
        }
        NavigableMap<Integer, String> restricted = subMapEx.subMap(2, true, 4, true);
        try {
            restricted.put(5, "v5");
        } catch (IllegalArgumentException ex) {
            System.out.println("往视图里放范围外的 key -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            restricted.subMap(3, true, 5, true);
        } catch (IllegalArgumentException ex) {
            System.out.println("在视图上再切出范围外子视图 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("tailMap-basic");
        TreeMap<Integer, String> tailMapBasic = new TreeMap<Integer, String>();
        for (int i = 1; i <= 5; i++) {
            tailMapBasic.put(i, "v" + i);
        }
        SortedMap<Integer, String> tail3 = tailMapBasic.tailMap(3);
        System.out.println("tailMap(3) 从 3 起且包含 3 -> " + tail3);
        System.out.println("tailMap(3, false) 不含 3 -> " + tailMapBasic.tailMap(3, false));
        tail3.remove(4);
        System.out.println("从视图删掉 4 后原 map -> " + tailMapBasic);

        section("tailMap-exception");
        TreeMap<Integer, String> tailMapEx = new TreeMap<Integer, String>();
        for (int i = 1; i <= 5; i++) {
            tailMapEx.put(i, "v" + i);
        }
        try {
            tailMapEx.tailMap(null);
        } catch (NullPointerException ex) {
            System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            ((TreeMap) tailMapEx).tailMap("x").containsKey(3);
        } catch (ClassCastException ex) {
            System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
        }
        NavigableMap<Integer, String> tailView = tailMapEx.tailMap(3, true);
        try {
            tailView.put(2, "v2");
        } catch (IllegalArgumentException ex) {
            System.out.println("往视图里放小于下界的 key -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }
        try {
            tailView.tailMap(2, true);
        } catch (IllegalArgumentException ex) {
            System.out.println("在视图上切出更小的下界 -> " + ex.getClass().getName() + " - " + ex.getMessage());
        }

        section("values-basic");
        TreeMap<String, Integer> valuesMap = new TreeMap<String, Integer>();
        valuesMap.put("b", 20);
        valuesMap.put("a", 10);
        valuesMap.put("c", 30);
        Collection<Integer> values = valuesMap.values();
        System.out.println("values() 按 key 升序排列 -> " + values);
        System.out.println("contains 20 -> " + values.contains(20) + "，size -> " + values.size());

        section("values-view");
        TreeMap<String, Integer> valuesViewMap = new TreeMap<String, Integer>();
        valuesViewMap.put("a", 10);
        valuesViewMap.put("b", 20);
        valuesViewMap.put("c", 20);
        Collection<Integer> viewValues = valuesViewMap.values();
        System.out.println("视图 remove(20) 删掉第一条匹配项 -> " + viewValues.remove(20) + "，map 变成 " + valuesViewMap);
        valuesViewMap.put("d", 40);
        System.out.println("改 map 后视图同步 -> " + viewValues);
        try {
            viewValues.add(99);
        } catch (UnsupportedOperationException ex) {
            System.out.println("values 视图不支持 add -> " + ex.getClass().getName());
        }
    }
}

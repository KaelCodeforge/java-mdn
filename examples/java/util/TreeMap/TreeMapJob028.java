import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/** TreeMap 的构造、导航查找、视图与顺序维持示例 */
public class TreeMapJob028 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-natural");
        TreeMap<String, Integer> natural = new TreeMap<>();
        natural.put("banana", 2);
        natural.put("apple", 1);
        natural.put("cherry", 3);
        System.out.println("自然顺序: " + natural);

        section("constructors-comparator");
        TreeMap<String, Integer> byLength = new TreeMap<>(Comparator.comparingInt(String::length));
        byLength.put("ccc", 3);
        byLength.put("a", 1);
        byLength.put("bb", 2);
        System.out.println("按长度排序: " + byLength);
        System.out.println("comparator() 非 null -> " + (byLength.comparator() != null));

        section("constructors-map");
        Map<String, Integer> source = new HashMap<>();
        source.put("b", 2);
        source.put("a", 1);
        source.put("c", 3);
        TreeMap<String, Integer> fromMap = new TreeMap<>(source);
        System.out.println("从 Map 构造: " + fromMap);
        try {
            new TreeMap<String, Integer>((Map<String, Integer>) null);
        } catch (NullPointerException e) {
            System.out.println("源 Map 为 null -> " + e.getClass().getSimpleName());
        }
        Map<Object, String> notComparable = new HashMap<>();
        notComparable.put(Integer.valueOf(1), "number");
        notComparable.put("two", "string");
        try {
            new TreeMap<Object, String>(notComparable);
        } catch (ClassCastException e) {
            System.out.println("键彼此不可比较 -> " + e.getClass().getSimpleName());
        }

        section("constructors-sortedmap");
        TreeMap<String, Integer> desc = new TreeMap<>(Collections.reverseOrder());
        desc.put("a", 1);
        desc.put("c", 3);
        desc.put("b", 2);
        TreeMap<String, Integer> copy = new TreeMap<>(desc);
        System.out.println("保留原有序表的顺序: " + copy);
        System.out.println("沿用同一个比较器 -> " + (copy.comparator() == desc.comparator()));
        try {
            new TreeMap<String, Integer>((SortedMap<String, Integer>) null);
        } catch (NullPointerException e) {
            System.out.println("源 SortedMap 为 null -> " + e.getClass().getSimpleName());
        }

        section("ceilingEntry-basic");
        TreeMap<Integer, String> ceilMap = new TreeMap<>();
        ceilMap.put(10, "ten");
        ceilMap.put(20, "twenty");
        ceilMap.put(30, "thirty");
        ceilMap.put(40, "forty");
        System.out.println("ceilingEntry(25) -> " + ceilMap.ceilingEntry(25));
        System.out.println("ceilingEntry(20) 精确命中 -> " + ceilMap.ceilingEntry(20));
        System.out.println("ceilingEntry(5) -> " + ceilMap.ceilingEntry(5));
        System.out.println("ceilingEntry(40) -> " + ceilMap.ceilingEntry(40));
        System.out.println("ceilingEntry(50) -> " + ceilMap.ceilingEntry(50));

        section("ceilingEntry-snapshot");
        TreeMap<Integer, String> ceilSnap = new TreeMap<>();
        ceilSnap.put(1, "one");
        Map.Entry<Integer, String> ceilEntry = ceilSnap.ceilingEntry(1);
        try {
            ceilEntry.setValue("uno");
        } catch (UnsupportedOperationException e) {
            System.out.println("返回的 Entry 是快照，setValue -> " + e.getClass().getSimpleName());
        }
        System.out.println("原 map 未变: " + ceilSnap);

        section("ceilingEntry-errors");
        TreeMap<Object, Integer> ceilMixed = new TreeMap<>();
        ceilMixed.put("b", 2);
        try {
            ceilMixed.ceilingEntry(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            ceilMixed.ceilingEntry(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("ceilingKey-basic");
        TreeMap<Integer, String> ceilKeyMap = new TreeMap<>();
        ceilKeyMap.put(10, "ten");
        ceilKeyMap.put(20, "twenty");
        ceilKeyMap.put(30, "thirty");
        ceilKeyMap.put(40, "forty");
        System.out.println("ceilingKey(25) -> " + ceilKeyMap.ceilingKey(25));
        System.out.println("ceilingKey(20) 精确命中 -> " + ceilKeyMap.ceilingKey(20));
        System.out.println("ceilingKey(5) -> " + ceilKeyMap.ceilingKey(5));
        System.out.println("ceilingKey(50) -> " + ceilKeyMap.ceilingKey(50));

        section("ceilingKey-errors");
        TreeMap<Object, Integer> ceilKeyMixed = new TreeMap<>();
        ceilKeyMixed.put("b", 2);
        try {
            ceilKeyMixed.ceilingKey(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            ceilKeyMixed.ceilingKey(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("clear-basic");
        TreeMap<String, Integer> clearMap = new TreeMap<>();
        clearMap.put("a", 1);
        clearMap.put("b", 2);
        Set<String> clearKeys = clearMap.keySet();
        System.out.println("clear 前 size -> " + clearMap.size());
        clearMap.clear();
        System.out.println("clear 后 size -> " + clearMap.size() + "，isEmpty -> " + clearMap.isEmpty());
        System.out.println("键视图同步变空 -> " + clearKeys.isEmpty());
        clearMap.clear();
        System.out.println("对空 map 再 clear -> size " + clearMap.size());
        clearMap.put("c", 3);
        System.out.println("clear 后可继续写入 -> " + clearMap);

        section("clone-basic");
        TreeMap<String, Integer> cloneOrig = new TreeMap<>();
        cloneOrig.put("a", 1);
        cloneOrig.put("b", 2);
        @SuppressWarnings("unchecked")
        TreeMap<String, Integer> cloneCopy = (TreeMap<String, Integer>) cloneOrig.clone();
        System.out.println("是不同对象 -> " + (cloneCopy != cloneOrig));
        System.out.println("内容相等 -> " + cloneCopy.equals(cloneOrig));
        System.out.println("仍是 TreeMap -> " + (cloneCopy instanceof TreeMap));
        cloneCopy.put("c", 3);
        System.out.println("改副本后原 map -> " + cloneOrig);
        System.out.println("副本 -> " + cloneCopy);
        TreeMap<String, Integer> descOrig = new TreeMap<>(Collections.reverseOrder());
        descOrig.put("a", 1);
        descOrig.put("b", 2);
        @SuppressWarnings("unchecked")
        TreeMap<String, Integer> descClone = (TreeMap<String, Integer>) descOrig.clone();
        System.out.println("副本保留比较器 -> " + (descClone.comparator() == descOrig.comparator()));
        System.out.println("副本顺序 -> " + descClone);

        section("clone-shallow");
        TreeMap<String, StringBuilder> shallowOrig = new TreeMap<>();
        StringBuilder shared = new StringBuilder("hi");
        shallowOrig.put("k", shared);
        @SuppressWarnings("unchecked")
        TreeMap<String, StringBuilder> shallowCopy = (TreeMap<String, StringBuilder>) shallowOrig.clone();
        System.out.println("value 是同一个对象 -> " + (shallowCopy.get("k") == shared));
        shallowCopy.get("k").append("!");
        System.out.println("通过副本改值对象，原 map 可见 -> " + shallowOrig.get("k"));

        section("comparator-natural");
        TreeMap<String, Integer> naturalCmp = new TreeMap<>();
        naturalCmp.put("a", 1);
        System.out.println("自然顺序的 comparator() -> " + naturalCmp.comparator());

        section("comparator-custom");
        Comparator<String> reverse = Collections.reverseOrder();
        TreeMap<String, Integer> customCmp = new TreeMap<>(reverse);
        customCmp.put("a", 1);
        customCmp.put("b", 2);
        System.out.println("原样返回传入的比较器 -> " + (customCmp.comparator() == reverse));
        System.out.println("键顺序 -> " + customCmp.keySet());

        section("containsKey-basic");
        TreeMap<String, Integer> containsMap = new TreeMap<>();
        containsMap.put("apple", 1);
        containsMap.put("empty", null);
        System.out.println("存在 -> " + containsMap.containsKey("apple"));
        System.out.println("存在但值为 null -> " + containsMap.containsKey("empty"));
        System.out.println("不存在 -> " + containsMap.containsKey("banana"));

        section("containsKey-errors");
        TreeMap<Object, Integer> containsMixed = new TreeMap<>();
        containsMixed.put("a", 1);
        try {
            containsMixed.containsKey(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            containsMixed.containsKey(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("containsValue-basic");
        TreeMap<String, Integer> valueMap = new TreeMap<>();
        valueMap.put("a", 1);
        valueMap.put("b", null);
        System.out.println("包含 1 -> " + valueMap.containsValue(1));
        System.out.println("包含 2 -> " + valueMap.containsValue(2));
        System.out.println("包含 null -> " + valueMap.containsValue(null));
        TreeMap<String, String> textMap = new TreeMap<>();
        textMap.put("k", new String("value"));
        System.out.println("按 equals 比较值 -> " + textMap.containsValue("value"));

        section("descendingKeySet-basic");
        TreeMap<Integer, String> descSetMap = new TreeMap<>();
        descSetMap.put(1, "one");
        descSetMap.put(2, "two");
        descSetMap.put(3, "three");
        NavigableSet<Integer> descKeys = descSetMap.descendingKeySet();
        System.out.println("降序键视图 -> " + descKeys);
        System.out.println("first() 是最大键 -> " + descKeys.first());
        System.out.println("last() 是最小键 -> " + descKeys.last());

        section("descendingKeySet-backed");
        TreeMap<Integer, String> descSetBacked = new TreeMap<>();
        descSetBacked.put(1, "one");
        descSetBacked.put(2, "two");
        descSetBacked.put(3, "three");
        NavigableSet<Integer> backed = descSetBacked.descendingKeySet();
        backed.remove(2);
        System.out.println("从视图删除后 map -> " + descSetBacked);
        descSetBacked.put(4, "four");
        System.out.println("map 新增后视图 -> " + backed);
        try {
            backed.add(5);
        } catch (UnsupportedOperationException e) {
            System.out.println("视图不支持 add -> " + e.getClass().getSimpleName());
        }

        section("descendingMap-basic");
        TreeMap<Integer, String> descMapOrig = new TreeMap<>();
        descMapOrig.put(1, "one");
        descMapOrig.put(2, "two");
        descMapOrig.put(3, "three");
        NavigableMap<Integer, String> descView = descMapOrig.descendingMap();
        System.out.println("降序视图 -> " + descView);
        System.out.println("firstKey -> " + descView.firstKey() + "，lastKey -> " + descView.lastKey());
        System.out.println("两次 descendingMap() 回到正序 -> " + descView.descendingMap());
        System.out.println("降序视图 comparator() 非 null -> " + (descView.comparator() != null));

        section("descendingMap-backed");
        TreeMap<Integer, String> descMapBacked = new TreeMap<>();
        descMapBacked.put(1, "one");
        descMapBacked.put(2, "two");
        NavigableMap<Integer, String> descBacked = descMapBacked.descendingMap();
        descBacked.put(3, "three");
        System.out.println("通过降序视图写入后原 map -> " + descMapBacked);
        descMapBacked.remove(1);
        System.out.println("原 map 删除后降序视图 -> " + descBacked);

        section("entrySet-basic");
        TreeMap<String, Integer> entryMap = new TreeMap<>();
        entryMap.put("banana", 2);
        entryMap.put("apple", 1);
        entryMap.put("cherry", 3);
        Set<Map.Entry<String, Integer>> entries = entryMap.entrySet();
        for (Map.Entry<String, Integer> e : entries) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        System.out.println("entrySet 视图 -> " + entries);

        section("entrySet-backed");
        TreeMap<String, Integer> entryBacked = new TreeMap<>();
        entryBacked.put("a", 1);
        entryBacked.put("b", 2);
        Set<Map.Entry<String, Integer>> entryView = entryBacked.entrySet();
        Iterator<Map.Entry<String, Integer>> it = entryView.iterator();
        it.next();
        it.remove();
        System.out.println("迭代器 remove 后 map -> " + entryBacked);
        System.out.println("视图同步 -> " + entryView);
        entryBacked.put("c", 3);
        System.out.println("map 修改后视图 -> " + entryView);
        try {
            entryView.add(new java.util.AbstractMap.SimpleEntry<String, Integer>("d", 4));
        } catch (UnsupportedOperationException e) {
            System.out.println("视图不支持 add -> " + e.getClass().getSimpleName());
        }

        section("firstEntry-basic");
        TreeMap<Integer, String> firstMap = new TreeMap<>();
        firstMap.put(20, "twenty");
        firstMap.put(10, "ten");
        firstMap.put(30, "thirty");
        System.out.println("firstEntry -> " + firstMap.firstEntry());
        System.out.println("key -> " + firstMap.firstEntry().getKey()
                + "，value -> " + firstMap.firstEntry().getValue());
        TreeMap<Integer, String> firstEmpty = new TreeMap<>();
        System.out.println("空 map firstEntry -> " + firstEmpty.firstEntry());

        section("firstEntry-snapshot");
        TreeMap<Integer, String> firstSnap = new TreeMap<>();
        firstSnap.put(1, "one");
        Map.Entry<Integer, String> first = firstSnap.firstEntry();
        try {
            first.setValue("uno");
        } catch (UnsupportedOperationException e) {
            System.out.println("快照不支持 setValue -> " + e.getClass().getSimpleName());
        }
        System.out.println("原 map 未变 -> " + firstSnap);

        section("firstKey-basic");
        TreeMap<Integer, String> firstKeyMap = new TreeMap<>();
        firstKeyMap.put(20, "twenty");
        firstKeyMap.put(10, "ten");
        firstKeyMap.put(30, "thirty");
        System.out.println("firstKey -> " + firstKeyMap.firstKey());
        TreeMap<Integer, String> firstKeyEmpty = new TreeMap<>();
        try {
            firstKeyEmpty.firstKey();
        } catch (NoSuchElementException e) {
            System.out.println("空 map firstKey -> " + e.getClass().getSimpleName());
        }

        section("floorEntry-basic");
        TreeMap<Integer, String> floorMap = new TreeMap<>();
        floorMap.put(10, "ten");
        floorMap.put(20, "twenty");
        floorMap.put(30, "thirty");
        floorMap.put(40, "forty");
        System.out.println("floorEntry(25) -> " + floorMap.floorEntry(25));
        System.out.println("floorEntry(20) 精确命中 -> " + floorMap.floorEntry(20));
        System.out.println("floorEntry(5) -> " + floorMap.floorEntry(5));
        System.out.println("floorEntry(100) -> " + floorMap.floorEntry(100));

        section("floorEntry-snapshot");
        TreeMap<Integer, String> floorSnap = new TreeMap<>();
        floorSnap.put(1, "one");
        Map.Entry<Integer, String> floorEntry = floorSnap.floorEntry(1);
        try {
            floorEntry.setValue("uno");
        } catch (UnsupportedOperationException e) {
            System.out.println("返回的 Entry 是快照，setValue -> " + e.getClass().getSimpleName());
        }
        System.out.println("原 map 未变 -> " + floorSnap);

        section("floorEntry-errors");
        TreeMap<Object, Integer> floorMixed = new TreeMap<>();
        floorMixed.put("b", 2);
        try {
            floorMixed.floorEntry(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            floorMixed.floorEntry(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("floorKey-basic");
        TreeMap<Integer, String> floorKeyMap = new TreeMap<>();
        floorKeyMap.put(10, "ten");
        floorKeyMap.put(20, "twenty");
        floorKeyMap.put(30, "thirty");
        floorKeyMap.put(40, "forty");
        System.out.println("floorKey(25) -> " + floorKeyMap.floorKey(25));
        System.out.println("floorKey(20) 精确命中 -> " + floorKeyMap.floorKey(20));
        System.out.println("floorKey(5) -> " + floorKeyMap.floorKey(5));
        System.out.println("floorKey(100) -> " + floorKeyMap.floorKey(100));

        section("floorKey-errors");
        TreeMap<Object, Integer> floorKeyMixed = new TreeMap<>();
        floorKeyMixed.put("b", 2);
        try {
            floorKeyMixed.floorKey(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            floorKeyMixed.floorKey(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("forEach-basic");
        TreeMap<Integer, String> eachMap = new TreeMap<>();
        eachMap.put(3, "three");
        eachMap.put(1, "one");
        eachMap.put(2, "two");
        final StringBuilder order = new StringBuilder();
        eachMap.forEach((k, v) -> order.append(k).append('=').append(v).append(' '));
        System.out.println("回调顺序 -> " + order.toString().trim());
        final int[] sum = {0};
        eachMap.forEach((k, v) -> sum[0] += k);
        System.out.println("键求和 -> " + sum[0]);

        section("forEach-errors");
        TreeMap<Integer, String> eachNull = new TreeMap<>();
        eachNull.put(1, "one");
        try {
            eachNull.forEach(null);
        } catch (NullPointerException e) {
            System.out.println("action 为 null -> " + e.getClass().getSimpleName());
        }
        TreeMap<Integer, String> eachMutable = new TreeMap<>();
        eachMutable.put(1, "one");
        eachMutable.put(2, "two");
        eachMutable.put(3, "three");
        try {
            eachMutable.forEach((k, v) -> {
                if (k == 2) {
                    eachMutable.remove(k);
                }
            });
        } catch (ConcurrentModificationException e) {
            System.out.println("遍历中结构性修改 -> " + e.getClass().getSimpleName());
        }

        section("get-basic");
        TreeMap<String, Integer> getMap = new TreeMap<>();
        getMap.put("apple", 1);
        getMap.put("explicitNull", null);
        System.out.println("存在 -> " + getMap.get("apple"));
        System.out.println("不存在 -> " + getMap.get("banana"));
        System.out.println("显式映射为 null -> " + getMap.get("explicitNull"));
        System.out.println("containsKey 区分 -> " + getMap.containsKey("explicitNull")
                + " / " + getMap.containsKey("banana"));

        section("get-errors");
        TreeMap<Object, Integer> getMixed = new TreeMap<>();
        getMixed.put("a", 1);
        try {
            getMixed.get(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            getMixed.get(Integer.valueOf(2));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("headMap-basic");
        TreeMap<Integer, String> headSrc = new TreeMap<>();
        headSrc.put(10, "ten");
        headSrc.put(20, "twenty");
        headSrc.put(30, "thirty");
        headSrc.put(40, "forty");
        SortedMap<Integer, String> lessThan30 = headSrc.headMap(30);
        System.out.println("headMap(30) 不含 30 -> " + lessThan30);
        NavigableMap<Integer, String> upTo20 = headSrc.headMap(20, true);
        System.out.println("headMap(20, true) 包含 20 -> " + upTo20);
        System.out.println("headMap(20) 等价于 headMap(20, false) -> "
                + headSrc.headMap(20).equals(headSrc.headMap(20, false)));
        System.out.println("端点是当前最小键时为空 -> " + headSrc.headMap(10));

        section("headMap-backed");
        TreeMap<Integer, String> headBacked = new TreeMap<>();
        headBacked.put(10, "ten");
        headBacked.put(20, "twenty");
        headBacked.put(30, "thirty");
        NavigableMap<Integer, String> head = headBacked.headMap(20, true);
        head.put(15, "fifteen");
        head.put(20, "TWENTY");
        System.out.println("通过视图修改后原 map -> " + headBacked);
        headBacked.put(5, "five");
        System.out.println("原 map 修改后视图 -> " + head);
        try {
            head.put(25, "twenty-five");
        } catch (IllegalArgumentException e) {
            System.out.println("越界写入 -> " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }

        section("headMap-errors");
        TreeMap<Integer, String> headErrMap = new TreeMap<>();
        headErrMap.put(10, "ten");
        try {
            headErrMap.headMap(null);
        } catch (NullPointerException e) {
            System.out.println("toKey 为 null -> " + e.getClass().getSimpleName());
        }
        SortedMap<Integer, String> bounded = headErrMap.headMap(30);
        try {
            bounded.headMap(40);
        } catch (IllegalArgumentException e) {
            System.out.println("新端点超出该视图范围 -> " + e.getClass().getSimpleName()
                    + "，消息 " + e.getMessage());
        }

        section("higherEntry-basic");
        TreeMap<Integer, String> higherMap = new TreeMap<>();
        higherMap.put(10, "ten");
        higherMap.put(20, "twenty");
        higherMap.put(30, "thirty");
        higherMap.put(40, "forty");
        System.out.println("higherEntry(20) -> " + higherMap.higherEntry(20));
        System.out.println("higherEntry(25) -> " + higherMap.higherEntry(25));
        System.out.println("higherEntry(5) -> " + higherMap.higherEntry(5));
        System.out.println("higherEntry(40) -> " + higherMap.higherEntry(40));

        section("higherEntry-snapshot");
        TreeMap<Integer, String> higherSnap = new TreeMap<>();
        higherSnap.put(1, "one");
        Map.Entry<Integer, String> higherEntry = higherSnap.higherEntry(0);
        try {
            higherEntry.setValue("uno");
        } catch (UnsupportedOperationException e) {
            System.out.println("返回的 Entry 是快照，setValue -> " + e.getClass().getSimpleName());
        }
        System.out.println("原 map 未变 -> " + higherSnap);

        section("higherEntry-errors");
        TreeMap<Object, Integer> higherMixed = new TreeMap<>();
        higherMixed.put("b", 2);
        try {
            higherMixed.higherEntry(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            higherMixed.higherEntry(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("higherKey-basic");
        TreeMap<Integer, String> higherKeyMap = new TreeMap<>();
        higherKeyMap.put(10, "ten");
        higherKeyMap.put(20, "twenty");
        higherKeyMap.put(30, "thirty");
        higherKeyMap.put(40, "forty");
        System.out.println("higherKey(20) -> " + higherKeyMap.higherKey(20));
        System.out.println("higherKey(25) -> " + higherKeyMap.higherKey(25));
        System.out.println("higherKey(5) -> " + higherKeyMap.higherKey(5));
        System.out.println("higherKey(40) -> " + higherKeyMap.higherKey(40));

        section("higherKey-errors");
        TreeMap<Object, Integer> higherKeyMixed = new TreeMap<>();
        higherKeyMixed.put("b", 2);
        try {
            higherKeyMixed.higherKey(null);
        } catch (NullPointerException e) {
            System.out.println("null 键 -> " + e.getClass().getSimpleName());
        }
        try {
            higherKeyMixed.higherKey(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
        }

        section("keySet-basic");
        TreeMap<String, Integer> keyMap = new TreeMap<>();
        keyMap.put("banana", 2);
        keyMap.put("apple", 1);
        keyMap.put("cherry", 3);
        Set<String> keys = keyMap.keySet();
        System.out.println("升序键视图 -> " + keys);
        for (String k : keys) {
            System.out.println("遍历 key -> " + k);
        }

        section("keySet-backed");
        TreeMap<String, Integer> keyBacked = new TreeMap<>();
        keyBacked.put("a", 1);
        keyBacked.put("b", 2);
        keyBacked.put("c", 3);
        Set<String> keyView = keyBacked.keySet();
        keyView.remove("b");
        System.out.println("从视图移除后 map -> " + keyBacked);
        keyBacked.put("d", 4);
        System.out.println("map 修改后视图 -> " + keyView);
        try {
            keyView.add("e");
        } catch (UnsupportedOperationException e) {
            System.out.println("视图不支持 add -> " + e.getClass().getSimpleName());
        }
        keyView.clear();
        System.out.println("clear 视图后 map -> " + keyBacked);

        section("lastEntry-basic");
        TreeMap<Integer, String> lastMap = new TreeMap<>();
        lastMap.put(20, "twenty");
        lastMap.put(10, "ten");
        lastMap.put(30, "thirty");
        System.out.println("lastEntry -> " + lastMap.lastEntry());
        System.out.println("key -> " + lastMap.lastEntry().getKey()
                + "，value -> " + lastMap.lastEntry().getValue());
        TreeMap<Integer, String> lastEmpty = new TreeMap<>();
        System.out.println("空 map lastEntry -> " + lastEmpty.lastEntry());

        section("lastEntry-snapshot");
        TreeMap<Integer, String> lastSnap = new TreeMap<>();
        lastSnap.put(1, "one");
        Map.Entry<Integer, String> last = lastSnap.lastEntry();
        try {
            last.setValue("uno");
        } catch (UnsupportedOperationException e) {
            System.out.println("快照不支持 setValue -> " + e.getClass().getSimpleName());
        }
        System.out.println("原 map 未变 -> " + lastSnap);

        section("class-basic");
        TreeMap<String, Integer> scores = new TreeMap<>();
        scores.put("carol", 80);
        scores.put("alice", 95);
        scores.put("bob", 70);
        System.out.println("按 key 排序 -> " + scores);
        System.out.println("最小/最大键 -> " + scores.firstKey() + " / " + scores.lastKey());
        System.out.println("ceilingKey(\"bob\") -> " + scores.ceilingKey("bob"));
        System.out.println("headMap(\"carol\") -> " + scores.headMap("carol"));
    }
}

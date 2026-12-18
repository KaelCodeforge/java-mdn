import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.TreeMap;

/** NavigableMap 的 18 个成员：四个方向的邻近查找、首尾条目、逆序视图与范围视图等 */
public class NavigableMapJob059 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static NavigableMap<Integer, String> sample() {
        NavigableMap<Integer, String> map = new TreeMap<>();
        map.put(10, "a");
        map.put(20, "b");
        map.put(30, "c");
        map.put(40, "d");
        return map;
    }

    public static void main(String[] args) {
        section("ceilingEntry");
        NavigableMap<Integer, String> mapCeilingEntry = sample();
        System.out.println("ceilingEntry(25) -> " + mapCeilingEntry.ceilingEntry(25));
        System.out.println("ceilingEntry(30) -> " + mapCeilingEntry.ceilingEntry(30));
        System.out.println("ceilingEntry(50) -> " + mapCeilingEntry.ceilingEntry(50));

        section("ceilingKey");
        NavigableMap<Integer, String> mapCeilingKey = sample();
        System.out.println("ceilingKey(25) -> " + mapCeilingKey.ceilingKey(25));
        System.out.println("ceilingKey(30) -> " + mapCeilingKey.ceilingKey(30));
        System.out.println("ceilingKey(50) -> " + mapCeilingKey.ceilingKey(50));

        section("floorEntry");
        NavigableMap<Integer, String> mapFloorEntry = sample();
        System.out.println("floorEntry(25) -> " + mapFloorEntry.floorEntry(25));
        System.out.println("floorEntry(20) -> " + mapFloorEntry.floorEntry(20));
        System.out.println("floorEntry(5) -> " + mapFloorEntry.floorEntry(5));

        section("floorKey");
        NavigableMap<Integer, String> mapFloorKey = sample();
        System.out.println("floorKey(25) -> " + mapFloorKey.floorKey(25));
        System.out.println("floorKey(20) -> " + mapFloorKey.floorKey(20));
        System.out.println("floorKey(5) -> " + mapFloorKey.floorKey(5));

        section("higherEntry");
        NavigableMap<Integer, String> mapHigherEntry = sample();
        System.out.println("higherEntry(25) -> " + mapHigherEntry.higherEntry(25));
        System.out.println("higherEntry(30) -> " + mapHigherEntry.higherEntry(30));
        System.out.println("higherEntry(40) -> " + mapHigherEntry.higherEntry(40));

        section("higherKey");
        NavigableMap<Integer, String> mapHigherKey = sample();
        System.out.println("higherKey(25) -> " + mapHigherKey.higherKey(25));
        System.out.println("higherKey(30) -> " + mapHigherKey.higherKey(30));
        System.out.println("higherKey(40) -> " + mapHigherKey.higherKey(40));

        section("lowerEntry");
        NavigableMap<Integer, String> mapLowerEntry = sample();
        System.out.println("lowerEntry(25) -> " + mapLowerEntry.lowerEntry(25));
        System.out.println("lowerEntry(20) -> " + mapLowerEntry.lowerEntry(20));
        System.out.println("lowerEntry(10) -> " + mapLowerEntry.lowerEntry(10));

        section("lowerKey");
        NavigableMap<Integer, String> mapLowerKey = sample();
        System.out.println("lowerKey(25) -> " + mapLowerKey.lowerKey(25));
        System.out.println("lowerKey(20) -> " + mapLowerKey.lowerKey(20));
        System.out.println("lowerKey(10) -> " + mapLowerKey.lowerKey(10));

        section("firstEntry");
        NavigableMap<Integer, String> mapFirstEntry = sample();
        System.out.println("firstEntry() -> " + mapFirstEntry.firstEntry());
        NavigableMap<Integer, String> emptyFirstEntry = new TreeMap<>();
        System.out.println("空 map 的 firstEntry() -> " + emptyFirstEntry.firstEntry());

        section("lastEntry");
        NavigableMap<Integer, String> mapLastEntry = sample();
        System.out.println("lastEntry() -> " + mapLastEntry.lastEntry());
        NavigableMap<Integer, String> emptyLastEntry = new TreeMap<>();
        System.out.println("空 map 的 lastEntry() -> " + emptyLastEntry.lastEntry());

        section("pollFirstEntry");
        NavigableMap<Integer, String> mapPollFirst = sample();
        System.out.println("pollFirstEntry() -> " + mapPollFirst.pollFirstEntry());
        System.out.println("poll 之后的 map -> " + mapPollFirst);
        NavigableMap<Integer, String> emptyPollFirst = new TreeMap<>();
        System.out.println("空 map 的 pollFirstEntry() -> " + emptyPollFirst.pollFirstEntry());

        section("pollLastEntry");
        NavigableMap<Integer, String> mapPollLast = sample();
        System.out.println("pollLastEntry() -> " + mapPollLast.pollLastEntry());
        System.out.println("poll 之后的 map -> " + mapPollLast);
        NavigableMap<Integer, String> emptyPollLast = new TreeMap<>();
        System.out.println("空 map 的 pollLastEntry() -> " + emptyPollLast.pollLastEntry());

        section("descendingMap");
        NavigableMap<Integer, String> mapDescending = sample();
        NavigableMap<Integer, String> descending = mapDescending.descendingMap();
        System.out.println("descendingMap() -> " + descending);
        descending.put(35, "e");
        System.out.println("在逆序视图里 put(35, e) 后原 map -> " + mapDescending);
        System.out.println("连续两次 descendingMap() -> " + mapDescending.descendingMap().descendingMap());

        section("descendingKeySet");
        NavigableMap<Integer, String> mapDescKeySet = sample();
        NavigableSet<Integer> descKeys = mapDescKeySet.descendingKeySet();
        System.out.println("descendingKeySet() -> " + descKeys);
        System.out.println("descKeys.remove(20) -> " + descKeys.remove(20));
        System.out.println("删除后原 map -> " + mapDescKeySet);
        try {
            descKeys.add(50);
        } catch (UnsupportedOperationException ex) {
            System.out.println("descendingKeySet 不支持 add -> " + ex.getClass().getSimpleName());
        }

        section("navigableKeySet");
        NavigableMap<Integer, String> mapKeySet = sample();
        NavigableSet<Integer> keys = mapKeySet.navigableKeySet();
        System.out.println("navigableKeySet() -> " + keys);
        System.out.println("keys.ceiling(25) -> " + keys.ceiling(25));
        System.out.println("keys.remove(20) -> " + keys.remove(20));
        System.out.println("删除后原 map -> " + mapKeySet);
        try {
            keys.add(50);
        } catch (UnsupportedOperationException ex) {
            System.out.println("navigableKeySet 不支持 add -> " + ex.getClass().getSimpleName());
        }

        section("headMap");
        NavigableMap<Integer, String> mapHead = sample();
        System.out.println("headMap(30) -> " + mapHead.headMap(30));
        System.out.println("headMap(30, false) -> " + mapHead.headMap(30, false));
        System.out.println("headMap(30, true) -> " + mapHead.headMap(30, true));
        System.out.println("headMap(10, false) -> " + mapHead.headMap(10, false));
        mapHead.headMap(30).put(5, "e");
        System.out.println("通过 headMap 视图 put(5, e) 后原 map -> " + mapHead);
        try {
            mapHead.headMap(30).put(30, "x");
        } catch (IllegalArgumentException ex) {
            System.out.println("headMap 视图拒绝越界写入 -> " + ex.getClass().getSimpleName());
        }
        try {
            mapHead.headMap(30).headMap(35);
        } catch (IllegalArgumentException ex) {
            System.out.println("受限视图再取越界 headMap -> " + ex.getClass().getSimpleName());
        }

        section("tailMap");
        NavigableMap<Integer, String> mapTail = sample();
        System.out.println("tailMap(20) -> " + mapTail.tailMap(20));
        System.out.println("tailMap(20, true) -> " + mapTail.tailMap(20, true));
        System.out.println("tailMap(20, false) -> " + mapTail.tailMap(20, false));
        System.out.println("tailMap(50) -> " + mapTail.tailMap(50));
        mapTail.tailMap(20).put(45, "e");
        System.out.println("通过 tailMap 视图 put(45, e) 后原 map -> " + mapTail);
        try {
            mapTail.tailMap(20).put(10, "x");
        } catch (IllegalArgumentException ex) {
            System.out.println("tailMap 视图拒绝越界写入 -> " + ex.getClass().getSimpleName());
        }
        try {
            mapTail.tailMap(20).tailMap(10);
        } catch (IllegalArgumentException ex) {
            System.out.println("受限视图再取越界 tailMap -> " + ex.getClass().getSimpleName());
        }

        section("subMap");
        NavigableMap<Integer, String> mapSub = sample();
        System.out.println("subMap(15, 35) -> " + mapSub.subMap(15, 35));
        System.out.println("subMap(20, true, 30, true) -> " + mapSub.subMap(20, true, 30, true));
        System.out.println("subMap(20, false, 30, false) -> " + mapSub.subMap(20, false, 30, false));
        System.out.println("subMap(20, true, 20, true) -> " + mapSub.subMap(20, true, 20, true));
        System.out.println("subMap(20, true, 20, false) -> " + mapSub.subMap(20, true, 20, false));
        mapSub.subMap(15, 35).put(25, "e");
        System.out.println("通过 subMap 视图 put(25, e) 后原 map -> " + mapSub);
        try {
            mapSub.subMap(30, 10);
        } catch (IllegalArgumentException ex) {
            System.out.println("fromKey > toKey 的 subMap -> " + ex.getClass().getSimpleName());
        }
        try {
            mapSub.subMap(15, 35).put(5, "x");
        } catch (IllegalArgumentException ex) {
            System.out.println("subMap 视图拒绝越界写入 -> " + ex.getClass().getSimpleName());
        }
    }
}

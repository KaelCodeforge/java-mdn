import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/** Collections 的 sort / swap / singletonMap 以及四大类包装视图（不可变、线程安全）的示例 */
public class CollectionsJob013 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        // ---------- singletonMap ----------
        section("singletonMap-basic");
        Map<String, Integer> single = Collections.singletonMap("one", 1);
        System.out.println("size = " + single.size());
        System.out.println("get(one) = " + single.get("one"));
        System.out.println("get(two) = " + single.get("two"));
        System.out.println("keySet = " + single.keySet());
        System.out.println("toString = " + single);
        System.out.println("equals 同内容 map = " + single.equals(Collections.singletonMap("one", 1)));

        section("singletonMap-immutable");
        Map<String, Integer> fixed = Collections.singletonMap("one", 1);
        try {
            fixed.put("two", 2);
        } catch (UnsupportedOperationException e) {
            System.out.println("put -> " + e.getClass().getSimpleName());
        }
        try {
            fixed.remove("one");
        } catch (UnsupportedOperationException e) {
            System.out.println("remove -> " + e.getClass().getSimpleName());
        }
        try {
            fixed.clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("clear -> " + e.getClass().getSimpleName());
        }
        try {
            fixed.putAll(Collections.singletonMap("two", 2));
        } catch (UnsupportedOperationException e) {
            System.out.println("putAll -> " + e.getClass().getSimpleName());
        }

        // ---------- sort ----------
        section("sort-natural");
        List<String> words = new ArrayList<>(Arrays.asList("banana", "apple", "cherry", "date"));
        Collections.sort(words);
        System.out.println("自然序升序 = " + words);
        List<String> stable = new ArrayList<>(Arrays.asList("b2", "a1", "b1", "a2"));
        Collections.sort(stable, new Comparator<String>() {
            public int compare(String left, String right) {
                return left.charAt(0) - right.charAt(0);
            }
        });
        System.out.println("只比较首字母，稳定排序 = " + stable);
        Collections.sort(stable, null);
        System.out.println("comparator 传 null 按自然序 = " + stable);

        section("sort-exception");
        List raw = new ArrayList();
        raw.add("s");
        raw.add(1);
        try {
            Collections.sort(raw);
        } catch (ClassCastException e) {
            System.out.println("混入不可互相比较的类型 -> " + e.getClass().getSimpleName());
        }
        List<String> fixedList = Collections.unmodifiableList(new ArrayList<>(Arrays.asList("b", "a")));
        try {
            Collections.sort(fixedList);
        } catch (UnsupportedOperationException e) {
            System.out.println("不可修改的列表 -> " + e.getClass().getSimpleName());
        }

        // ---------- swap ----------
        section("swap-basic");
        List<String> letters = new ArrayList<>(Arrays.asList("a", "b", "c", "d"));
        Collections.swap(letters, 0, 3);
        System.out.println("swap(0, 3) = " + letters);
        Collections.swap(letters, 1, 1);
        System.out.println("swap(1, 1) 不变 = " + letters);

        section("swap-out-of-range");
        List<String> items = new ArrayList<>(Arrays.asList("a", "b", "c"));
        try {
            Collections.swap(items, 0, 3);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("swap(0, 3) size=3 -> " + e.getClass().getSimpleName());
        }
        try {
            Collections.swap(items, -1, 0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("swap(-1, 0) -> " + e.getClass().getSimpleName());
        }

        // ---------- synchronizedCollection ----------
        section("synchronizedCollection-view");
        Collection<String> backingC = new ArrayList<>();
        Collection<String> syncC = Collections.synchronizedCollection(backingC);
        syncC.add("a");
        syncC.add("b");
        System.out.println("通过视图添加后 backing = " + backingC);
        backingC.add("c");
        System.out.println("通过 backing 添加后 sync = " + syncC);
        System.out.println("sync.contains(a) = " + syncC.contains("a"));
        int count = 0;
        synchronized (syncC) {
            Iterator<String> it = syncC.iterator();
            while (it.hasNext()) {
                it.next();
                count++;
            }
        }
        System.out.println("同步块内遍历元素数 = " + count);
        System.out.println("sync.equals(backing) = " + syncC.equals(backingC));
        try {
            Collections.synchronizedCollection(null);
        } catch (NullPointerException e) {
            System.out.println("包装 null -> " + e.getClass().getSimpleName());
        }

        // ---------- synchronizedList ----------
        section("synchronizedList-view");
        List<String> backingL = new ArrayList<>(Arrays.asList("x", "y"));
        List<String> syncL = Collections.synchronizedList(backingL);
        syncL.add("z");
        System.out.println("sync = " + syncL);
        System.out.println("backing 同步可见 = " + backingL);
        backingL.set(0, "X");
        System.out.println("sync.get(0) = " + syncL.get(0));
        System.out.println("sync.equals(backing) = " + syncL.equals(backingL));
        System.out.println("保留 RandomAccess = " + (syncL instanceof RandomAccess));
        List<String> snapshot = new ArrayList<>();
        synchronized (syncL) {
            for (String s : syncL) {
                snapshot.add(s);
            }
        }
        System.out.println("同步块内复制 = " + snapshot);

        // ---------- synchronizedMap ----------
        section("synchronizedMap-view");
        Map<String, Integer> backingM = new TreeMap<>();
        Map<String, Integer> syncM = Collections.synchronizedMap(backingM);
        syncM.put("a", 1);
        backingM.put("b", 2);
        System.out.println("sync = " + syncM);
        System.out.println("sync.size() = " + syncM.size());
        Map<String, Integer> copiedM = new TreeMap<>();
        synchronized (syncM) {
            for (Map.Entry<String, Integer> e : syncM.entrySet()) {
                copiedM.put(e.getKey(), e.getValue());
            }
        }
        System.out.println("同步块内遍历 entrySet = " + copiedM);
        System.out.println("sync.equals(backing) = " + syncM.equals(backingM));
        try {
            Collections.synchronizedMap(null);
        } catch (NullPointerException e) {
            System.out.println("包装 null -> " + e.getClass().getSimpleName());
        }

        // ---------- synchronizedNavigableMap ----------
        section("synchronizedNavigableMap-view");
        NavigableMap<String, Integer> backingNM = new TreeMap<>();
        backingNM.put("b", 2);
        backingNM.put("a", 1);
        backingNM.put("c", 3);
        NavigableMap<String, Integer> syncNM = Collections.synchronizedNavigableMap(backingNM);
        syncNM.put("d", 4);
        System.out.println("sync = " + syncNM);
        System.out.println("firstEntry = " + syncNM.firstEntry());
        System.out.println("floorEntry(b) = " + syncNM.floorEntry("b"));
        System.out.println("descendingKeySet = " + syncNM.descendingKeySet());
        NavigableMap<String, Integer> headNM = syncNM.headMap("c", true);
        synchronized (syncNM) {
            System.out.println("headMap(c, true) 内 = " + new TreeMap<>(headNM));
        }

        // ---------- synchronizedNavigableSet ----------
        section("synchronizedNavigableSet-view");
        NavigableSet<Integer> backingNS = new TreeSet<>(Arrays.asList(10, 20, 30));
        NavigableSet<Integer> syncNS = Collections.synchronizedNavigableSet(backingNS);
        syncNS.add(25);
        System.out.println("sync = " + syncNS);
        System.out.println("ceiling(22) = " + syncNS.ceiling(22));
        synchronized (syncNS) {
            System.out.println("同步块内降序遍历 = " + new ArrayList<>(syncNS.descendingSet()));
        }
        System.out.println("headSet(25, true) = " + syncNS.headSet(25, true));

        // ---------- synchronizedSet ----------
        section("synchronizedSet-view");
        Set<String> backingS = new LinkedHashSet<>(Arrays.asList("a", "b"));
        Set<String> syncS = Collections.synchronizedSet(backingS);
        syncS.add("c");
        System.out.println("sync = " + syncS);
        System.out.println("backing 同步可见 = " + backingS);
        System.out.println("sync.equals(backing) = " + syncS.equals(backingS));
        synchronized (syncS) {
            System.out.println("同步块内遍历 = " + new ArrayList<>(syncS));
        }

        // ---------- synchronizedSortedMap ----------
        section("synchronizedSortedMap-view");
        SortedMap<String, Integer> backingSM = new TreeMap<>();
        backingSM.put("c", 3);
        backingSM.put("a", 1);
        backingSM.put("b", 2);
        SortedMap<String, Integer> syncSM = Collections.synchronizedSortedMap(backingSM);
        syncSM.put("d", 4);
        System.out.println("sync = " + syncSM);
        System.out.println("firstKey = " + syncSM.firstKey() + ", lastKey = " + syncSM.lastKey());
        System.out.println("headMap(c) = " + new TreeMap<>(syncSM.headMap("c")));

        // ---------- synchronizedSortedSet ----------
        section("synchronizedSortedSet-view");
        SortedSet<String> backingSS = new TreeSet<>(Arrays.asList("banana", "apple", "cherry"));
        SortedSet<String> syncSS = Collections.synchronizedSortedSet(backingSS);
        syncSS.add("date");
        System.out.println("sync = " + syncSS);
        System.out.println("first = " + syncSS.first() + ", last = " + syncSS.last());
        synchronized (syncSS) {
            System.out.println("同步块内遍历 headSet(cherry) = " + new ArrayList<>(syncSS.headSet("cherry")));
        }

        // ---------- unmodifiableCollection ----------
        section("unmodifiableCollection-view");
        Collection<String> backingUC = new ArrayList<>(Arrays.asList("a", "b"));
        Collection<String> viewUC = Collections.unmodifiableCollection(backingUC);
        backingUC.add("c");
        System.out.println("backing 变化对视图可见 = " + viewUC);
        System.out.println("view.contains(b) = " + viewUC.contains("b"));
        try {
            viewUC.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }
        Iterator<String> itUC = viewUC.iterator();
        itUC.next();
        try {
            itUC.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("iterator.remove -> " + e.getClass().getSimpleName());
        }
        System.out.println("view.equals(backing) = " + viewUC.equals(backingUC));
        try {
            Collections.unmodifiableCollection(null);
        } catch (NullPointerException e) {
            System.out.println("包装 null -> " + e.getClass().getSimpleName());
        }

        // ---------- unmodifiableList ----------
        section("unmodifiableList-view");
        List<String> backingUL = new ArrayList<>(Arrays.asList("a", "b"));
        List<String> viewUL = Collections.unmodifiableList(backingUL);
        backingUL.add("c");
        System.out.println("view = " + viewUL);
        System.out.println("view.get(2) = " + viewUL.get(2));
        try {
            viewUL.set(0, "z");
        } catch (UnsupportedOperationException e) {
            System.out.println("set -> " + e.getClass().getSimpleName());
        }
        try {
            viewUL.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }
        try {
            viewUL.remove(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("remove -> " + e.getClass().getSimpleName());
        }
        try {
            viewUL.subList(0, 1).clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("subList.clear -> " + e.getClass().getSimpleName());
        }
        System.out.println("view.equals(backing) = " + viewUL.equals(backingUL));
        System.out.println("保留 RandomAccess = " + (viewUL instanceof RandomAccess));

        // ---------- unmodifiableMap ----------
        section("unmodifiableMap-view");
        Map<String, Integer> backingUM = new TreeMap<>();
        backingUM.put("a", 1);
        Map<String, Integer> viewUM = Collections.unmodifiableMap(backingUM);
        backingUM.put("b", 2);
        System.out.println("view = " + viewUM);
        System.out.println("view.get(b) = " + viewUM.get("b"));
        try {
            viewUM.put("c", 3);
        } catch (UnsupportedOperationException e) {
            System.out.println("put -> " + e.getClass().getSimpleName());
        }
        try {
            viewUM.remove("a");
        } catch (UnsupportedOperationException e) {
            System.out.println("remove -> " + e.getClass().getSimpleName());
        }
        try {
            viewUM.entrySet().iterator().next().setValue(9);
        } catch (UnsupportedOperationException e) {
            System.out.println("entry.setValue -> " + e.getClass().getSimpleName());
        }
        try {
            viewUM.keySet().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("keySet.clear -> " + e.getClass().getSimpleName());
        }
        System.out.println("view.equals(backing) = " + viewUM.equals(backingUM));

        // ---------- unmodifiableNavigableMap ----------
        section("unmodifiableNavigableMap-view");
        NavigableMap<String, Integer> backingUNM = new TreeMap<>();
        backingUNM.put("a", 1);
        backingUNM.put("b", 2);
        backingUNM.put("c", 3);
        NavigableMap<String, Integer> viewUNM = Collections.unmodifiableNavigableMap(backingUNM);
        backingUNM.put("d", 4);
        System.out.println("view = " + viewUNM);
        System.out.println("floorEntry(c) = " + viewUNM.floorEntry("c"));
        System.out.println("descendingKeySet = " + viewUNM.descendingKeySet());
        try {
            viewUNM.put("e", 5);
        } catch (UnsupportedOperationException e) {
            System.out.println("put -> " + e.getClass().getSimpleName());
        }
        try {
            viewUNM.pollFirstEntry();
        } catch (UnsupportedOperationException e) {
            System.out.println("pollFirstEntry -> " + e.getClass().getSimpleName());
        }
        try {
            viewUNM.headMap("b", true).clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("headMap.clear -> " + e.getClass().getSimpleName());
        }

        // ---------- unmodifiableNavigableSet ----------
        section("unmodifiableNavigableSet-view");
        NavigableSet<String> backingUNS = new TreeSet<>(Arrays.asList("a", "b", "c"));
        NavigableSet<String> viewUNS = Collections.unmodifiableNavigableSet(backingUNS);
        backingUNS.add("d");
        System.out.println("view = " + viewUNS);
        System.out.println("ceiling(b) = " + viewUNS.ceiling("b"));
        System.out.println("descendingSet = " + viewUNS.descendingSet());
        try {
            viewUNS.add("e");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }
        try {
            viewUNS.pollFirst();
        } catch (UnsupportedOperationException e) {
            System.out.println("pollFirst -> " + e.getClass().getSimpleName());
        }
        try {
            viewUNS.headSet("b", true).clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("headSet.clear -> " + e.getClass().getSimpleName());
        }

        // ---------- unmodifiableSet ----------
        section("unmodifiableSet-view");
        Set<String> backingUS = new LinkedHashSet<>(Arrays.asList("a", "b"));
        Set<String> viewUS = Collections.unmodifiableSet(backingUS);
        backingUS.add("c");
        System.out.println("view = " + viewUS);
        System.out.println("view.contains(c) = " + viewUS.contains("c"));
        try {
            viewUS.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }
        try {
            viewUS.remove("a");
        } catch (UnsupportedOperationException e) {
            System.out.println("remove -> " + e.getClass().getSimpleName());
        }
        try {
            viewUS.iterator().remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("iterator.remove -> " + e.getClass().getSimpleName());
        }

        // ---------- unmodifiableSortedMap ----------
        section("unmodifiableSortedMap-view");
        SortedMap<String, Integer> backingUSM = new TreeMap<>();
        backingUSM.put("a", 1);
        backingUSM.put("b", 2);
        SortedMap<String, Integer> viewUSM = Collections.unmodifiableSortedMap(backingUSM);
        backingUSM.put("c", 3);
        System.out.println("view = " + viewUSM);
        System.out.println("firstKey = " + viewUSM.firstKey());
        try {
            viewUSM.put("d", 4);
        } catch (UnsupportedOperationException e) {
            System.out.println("put -> " + e.getClass().getSimpleName());
        }
        try {
            viewUSM.headMap("b").clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("headMap.clear -> " + e.getClass().getSimpleName());
        }

        // ---------- unmodifiableSortedSet ----------
        section("unmodifiableSortedSet-view");
        SortedSet<String> backingUSS = new TreeSet<>(Arrays.asList("a", "b"));
        SortedSet<String> viewUSS = Collections.unmodifiableSortedSet(backingUSS);
        backingUSS.add("c");
        System.out.println("view = " + viewUSS);
        System.out.println("last = " + viewUSS.last());
        try {
            viewUSS.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }
        try {
            viewUSS.tailSet("b").clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("tailSet.clear -> " + e.getClass().getSimpleName());
        }
    }
}

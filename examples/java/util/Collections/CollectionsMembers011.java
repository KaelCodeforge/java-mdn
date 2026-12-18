import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

public class CollectionsMembers011 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        // ---------- EMPTY_LIST ----------
        section("EMPTY_LIST-basic");
        System.out.println("EMPTY_LIST.isEmpty() -> " + Collections.EMPTY_LIST.isEmpty());
        System.out.println("EMPTY_LIST.size() -> " + Collections.EMPTY_LIST.size());
        System.out.println("EMPTY_LIST.contains(\"x\") -> " + Collections.EMPTY_LIST.contains("x"));
        try {
            Collections.EMPTY_LIST.add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("EMPTY_LIST.add -> " + e.getClass().getSimpleName());
        }

        // ---------- EMPTY_MAP ----------
        section("EMPTY_MAP-basic");
        System.out.println("EMPTY_MAP.isEmpty() -> " + Collections.EMPTY_MAP.isEmpty());
        System.out.println("EMPTY_MAP.size() -> " + Collections.EMPTY_MAP.size());
        System.out.println("EMPTY_MAP.get(\"k\") -> " + Collections.EMPTY_MAP.get("k"));
        System.out.println("EMPTY_MAP.containsKey(\"k\") -> " + Collections.EMPTY_MAP.containsKey("k"));
        try {
            Collections.EMPTY_MAP.put("k", "v");
        } catch (UnsupportedOperationException e) {
            System.out.println("EMPTY_MAP.put -> " + e.getClass().getSimpleName());
        }

        // ---------- EMPTY_SET ----------
        section("EMPTY_SET-basic");
        System.out.println("EMPTY_SET.isEmpty() -> " + Collections.EMPTY_SET.isEmpty());
        System.out.println("EMPTY_SET.size() -> " + Collections.EMPTY_SET.size());
        System.out.println("EMPTY_SET.contains(\"x\") -> " + Collections.EMPTY_SET.contains("x"));
        try {
            Collections.EMPTY_SET.add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("EMPTY_SET.add -> " + e.getClass().getSimpleName());
        }

        // ---------- addAll ----------
        section("addAll-basic");
        List<String> flavors = new ArrayList<String>(Arrays.asList("Vanilla"));
        boolean changed = Collections.addAll(flavors, "Chocolate", "Strawberry");
        System.out.println("changed -> " + changed + "，flavors -> " + flavors);
        boolean emptyAdd = Collections.addAll(flavors);
        System.out.println("不传元素 changed -> " + emptyAdd + "，flavors -> " + flavors);
        List<String> target = new ArrayList<String>();
        String[] arr = {"A", "B"};
        System.out.println("传数组 changed -> " + Collections.addAll(target, arr) + "，target -> " + target);

        section("addAll-exceptions");
        try {
            Collections.addAll(Collections.<String>emptyList(), "x");
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变列表 -> " + e.getClass().getSimpleName());
        }
        try {
            Collections.addAll(new ArrayList<String>(), (String[]) null);
        } catch (NullPointerException e) {
            System.out.println("elements 为 null -> " + e.getClass().getSimpleName());
        }

        // ---------- asLifoQueue ----------
        section("asLifoQueue-basic");
        Deque<String> deque = new ArrayDeque<String>();
        Queue<String> queue = Collections.asLifoQueue(deque);
        queue.add("first");
        queue.add("second");
        queue.add("third");
        System.out.println("deque 内部顺序 -> " + deque);
        System.out.println("poll -> " + queue.poll());
        System.out.println("poll -> " + queue.poll());
        System.out.println("剩余 deque -> " + deque);
        System.out.println("queue.addAll -> " + queue.addAll(Arrays.asList("a", "b")));
        System.out.println("addAll 后 deque -> " + deque);
        System.out.println("再 poll -> " + queue.poll());

        // ---------- binarySearch ----------
        section("binarySearch-basic");
        List<Integer> nums = Arrays.asList(10, 20, 30, 40);
        System.out.println("查 30 -> " + Collections.binarySearch(nums, 30));
        System.out.println("查 25（不存在） -> " + Collections.binarySearch(nums, 25));
        System.out.println("查 5（比都小） -> " + Collections.binarySearch(nums, 5));
        System.out.println("查 50（比都大） -> " + Collections.binarySearch(nums, 50));

        section("binarySearch-comparator");
        List<Integer> sortedNums = Arrays.asList(10, 20, 30, 40);
        List<Integer> desc = Arrays.asList(40, 30, 20, 10);
        System.out.println("降序列表查 30 -> " + Collections.binarySearch(desc, 30, Collections.reverseOrder()));
        System.out.println("降序列表查 35 -> " + Collections.binarySearch(desc, 35, Collections.reverseOrder()));
        System.out.println("comparator 传 null 按自然顺序 -> " + Collections.binarySearch(sortedNums, 20, null));

        section("binarySearch-classcast");
        try {
            Collections.binarySearch((List) Arrays.asList(1, "two"), "two");
        } catch (ClassCastException e) {
            System.out.println("元素互不可比 -> " + e.getClass().getSimpleName());
        }

        // ---------- checkedCollection ----------
        section("checkedCollection-basic");
        List<String> list = new ArrayList<String>();
        Collection<String> checked = Collections.checkedCollection(list, String.class);
        System.out.println("返回的是视图: " + (checked == list));
        checked.add("a");
        checked.add(null);
        System.out.println("允许 null（底层 ArrayList 允许） -> " + checked);
        list.add("b");
        System.out.println("通过底层列表修改视图可见 -> " + checked);

        section("checkedCollection-wrong-type");
        List<String> backing = new ArrayList<String>(Arrays.asList("a", "b"));
        Collection raw = (Collection) Collections.checkedCollection(backing, String.class);
        try {
            raw.add(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("失败后内容不变 -> " + backing);

        // ---------- checkedList ----------
        section("checkedList-basic");
        List<String> list2 = new ArrayList<String>();
        List<String> checkedList = Collections.checkedList(list2, String.class);
        checkedList.add("x");
        checkedList.add("y");
        checkedList.set(0, "z");
        System.out.println("checkedList -> " + checkedList);

        section("checkedList-wrong-type");
        List<String> backingList = new ArrayList<String>(Arrays.asList("x", "y"));
        List rawList = (List) Collections.checkedList(backingList, String.class);
        try {
            rawList.set(0, Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("set 错误类型 -> " + e.getClass().getSimpleName());
        }
        try {
            rawList.add(Integer.valueOf(2));
        } catch (ClassCastException e) {
            System.out.println("add 错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedList 仍为 -> " + backingList);

        // ---------- checkedMap ----------
        section("checkedMap-basic");
        Map<String, Integer> map = new HashMap<String, Integer>();
        Map<String, Integer> checkedMap = Collections.checkedMap(map, String.class, Integer.class);
        checkedMap.put("a", 1);
        System.out.println("checkedMap -> " + checkedMap);

        section("checkedMap-wrong-type");
        Map<String, Integer> backingMap = new HashMap<String, Integer>();
        backingMap.put("a", 1);
        Map rawMap = (Map) Collections.checkedMap(backingMap, String.class, Integer.class);
        try {
            rawMap.put("b", "not-an-integer");
        } catch (ClassCastException e) {
            System.out.println("value 类型错误 -> " + e.getClass().getSimpleName());
        }
        try {
            rawMap.put(Integer.valueOf(1), 2);
        } catch (ClassCastException e) {
            System.out.println("key 类型错误 -> " + e.getClass().getSimpleName());
        }
        Map.Entry entry = (Map.Entry) rawMap.entrySet().iterator().next();
        try {
            entry.setValue("bad");
        } catch (ClassCastException e) {
            System.out.println("Entry.setValue 错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedMap 仍为 -> " + rawMap);

        // ---------- checkedNavigableMap ----------
        section("checkedNavigableMap-basic");
        NavigableMap<String, Integer> treeMap = new TreeMap<String, Integer>();
        NavigableMap<String, Integer> checkedNavMap =
                Collections.checkedNavigableMap(treeMap, String.class, Integer.class);
        checkedNavMap.put("b", 2);
        checkedNavMap.put("a", 1);
        System.out.println("firstKey -> " + checkedNavMap.firstKey() + "，lastEntry -> " + checkedNavMap.lastEntry());
        System.out.println("floorKey(\"bb\") -> " + checkedNavMap.floorKey("bb"));

        section("checkedNavigableMap-wrong-type");
        NavigableMap<String, Integer> backingNavMap = new TreeMap<String, Integer>();
        backingNavMap.put("a", 1);
        backingNavMap.put("b", 2);
        NavigableMap rawNavMap = (NavigableMap) Collections.checkedNavigableMap(backingNavMap, String.class, Integer.class);
        try {
            rawNavMap.put("c", "bad");
        } catch (ClassCastException e) {
            System.out.println("value 类型错误 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedNavigableMap 仍为 -> " + rawNavMap);

        // ---------- checkedNavigableSet ----------
        section("checkedNavigableSet-basic");
        NavigableSet<Integer> treeSet = new TreeSet<Integer>();
        NavigableSet<Integer> checkedNavSet = Collections.checkedNavigableSet(treeSet, Integer.class);
        checkedNavSet.add(10);
        checkedNavSet.add(20);
        System.out.println("ceiling(15) -> " + checkedNavSet.ceiling(15) + "，floor(15) -> " + checkedNavSet.floor(15));

        section("checkedNavigableSet-wrong-type");
        NavigableSet<Integer> backingNavSet = new TreeSet<Integer>(Arrays.asList(10, 20));
        Set rawNavSet = (Set) Collections.checkedNavigableSet(backingNavSet, Integer.class);
        try {
            rawNavSet.add("bad");
        } catch (ClassCastException e) {
            System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedNavigableSet 仍为 -> " + rawNavSet);

        // ---------- checkedQueue ----------
        section("checkedQueue-basic");
        Queue<String> dequeQueue = new ArrayDeque<String>();
        Queue<String> checkedQueue = Collections.checkedQueue(dequeQueue, String.class);
        checkedQueue.offer("a");
        checkedQueue.offer("b");
        System.out.println("peek -> " + checkedQueue.peek() + "，poll -> " + checkedQueue.poll());
        System.out.println("剩余 -> " + checkedQueue);

        section("checkedQueue-wrong-type");
        Queue<String> backingQueue = new ArrayDeque<String>(Arrays.asList("b"));
        Queue rawQueue = (Queue) Collections.checkedQueue(backingQueue, String.class);
        try {
            rawQueue.offer(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedQueue 仍为 -> " + rawQueue);

        // ---------- checkedSet ----------
        section("checkedSet-basic");
        Set<String> hashSet = new HashSet<String>();
        Set<String> checkedSet = Collections.checkedSet(hashSet, String.class);
        checkedSet.add("a");
        checkedSet.add("a");
        System.out.println("checkedSet -> " + checkedSet + "，size -> " + checkedSet.size());

        section("checkedSet-wrong-type");
        Set<String> backingSet = new HashSet<String>(Arrays.asList("a"));
        Set rawSet = (Set) Collections.checkedSet(backingSet, String.class);
        try {
            rawSet.add(Integer.valueOf(1));
        } catch (ClassCastException e) {
            System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedSet 仍为 -> " + rawSet);

        // ---------- checkedSortedMap ----------
        section("checkedSortedMap-basic");
        SortedMap<String, Integer> sortedMap = new TreeMap<String, Integer>();
        SortedMap<String, Integer> checkedSortedMap =
                Collections.checkedSortedMap(sortedMap, String.class, Integer.class);
        checkedSortedMap.put("b", 2);
        checkedSortedMap.put("a", 1);
        System.out.println("firstKey -> " + checkedSortedMap.firstKey() + "，lastKey -> " + checkedSortedMap.lastKey());

        section("checkedSortedMap-wrong-type");
        SortedMap<String, Integer> backingSortedMap = new TreeMap<String, Integer>();
        backingSortedMap.put("a", 1);
        backingSortedMap.put("b", 2);
        SortedMap rawSortedMap = (SortedMap) Collections.checkedSortedMap(backingSortedMap, String.class, Integer.class);
        try {
            rawSortedMap.put("c", "bad");
        } catch (ClassCastException e) {
            System.out.println("value 类型错误 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedSortedMap 仍为 -> " + rawSortedMap);

        // ---------- checkedSortedSet ----------
        section("checkedSortedSet-basic");
        SortedSet<Integer> sortedSet = new TreeSet<Integer>();
        SortedSet<Integer> checkedSortedSet = Collections.checkedSortedSet(sortedSet, Integer.class);
        checkedSortedSet.add(3);
        checkedSortedSet.add(1);
        checkedSortedSet.add(2);
        System.out.println("checkedSortedSet -> " + checkedSortedSet
                + "，first -> " + checkedSortedSet.first() + "，last -> " + checkedSortedSet.last());

        section("checkedSortedSet-wrong-type");
        SortedSet<Integer> backingSortedSet = new TreeSet<Integer>(Arrays.asList(1, 2, 3));
        SortedSet rawSortedSet = (SortedSet) Collections.checkedSortedSet(backingSortedSet, Integer.class);
        try {
            rawSortedSet.add("bad");
        } catch (ClassCastException e) {
            System.out.println("插入错误类型 -> " + e.getClass().getSimpleName());
        }
        System.out.println("checkedSortedSet 仍为 -> " + rawSortedSet);

        // ---------- copy ----------
        section("copy-basic");
        List<String> src = Arrays.asList("a", "b", "c");
        List<String> dest = new ArrayList<String>(Arrays.asList("x", "y", "z", "w"));
        Collections.copy(dest, src);
        System.out.println("dest -> " + dest);

        section("copy-exceptions");
        List<String> src2 = Arrays.asList("a", "b", "c");
        List<String> tooSmall = new ArrayList<String>(Arrays.asList("x"));
        try {
            Collections.copy(tooSmall, src2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("目标太短 -> " + e.getClass().getSimpleName());
        }
        List<String> unmodifiable = Collections.unmodifiableList(new ArrayList<String>(Arrays.asList("x", "y", "z")));
        try {
            Collections.copy(unmodifiable, src2);
        } catch (UnsupportedOperationException e) {
            System.out.println("目标不可变 -> " + e.getClass().getSimpleName());
        }

        // ---------- disjoint ----------
        section("disjoint-basic");
        System.out.println("[1,2,3] 与 [3,4] -> " + Collections.disjoint(Arrays.asList(1, 2, 3), Arrays.asList(3, 4)));
        System.out.println("[1,2,3] 与 [4,5] -> " + Collections.disjoint(Arrays.asList(1, 2, 3), Arrays.asList(4, 5)));
        System.out.println("空集合与 [1] -> " + Collections.disjoint(Collections.<Integer>emptyList(), Arrays.asList(1)));
        System.out.println("空集合与空集合 -> "
                + Collections.disjoint(Collections.<Integer>emptyList(), Collections.<Integer>emptyList()));
        System.out.println("[1,2] 与 [1,2] -> " + Collections.disjoint(Arrays.asList(1, 2), Arrays.asList(1, 2)));

        section("disjoint-null");
        List<Integer> nonEmpty = Arrays.asList(1);
        try {
            Collections.disjoint(Collections.<Integer>emptyList(), null);
        } catch (NullPointerException e) {
            System.out.println("其中一个是 null -> " + e.getClass().getSimpleName());
        }
        System.out.println("同一非空集合 -> " + Collections.disjoint(nonEmpty, nonEmpty));
        System.out.println("同一空集合 -> "
                + Collections.disjoint(Collections.<Integer>emptyList(), Collections.<Integer>emptyList()));

        // ---------- emptyEnumeration ----------
        section("emptyEnumeration-basic");
        Enumeration<String> enumeration = Collections.emptyEnumeration();
        System.out.println("hasMoreElements -> " + enumeration.hasMoreElements());
        try {
            enumeration.nextElement();
        } catch (NoSuchElementException e) {
            System.out.println("nextElement -> " + e.getClass().getSimpleName());
        }

        // ---------- emptyIterator ----------
        section("emptyIterator-basic");
        Iterator<String> iterator = Collections.emptyIterator();
        System.out.println("hasNext -> " + iterator.hasNext());
        try {
            iterator.next();
        } catch (NoSuchElementException e) {
            System.out.println("next -> " + e.getClass().getSimpleName());
        }
        try {
            iterator.remove();
        } catch (IllegalStateException e) {
            System.out.println("remove -> " + e.getClass().getSimpleName());
        }

        // ---------- emptyList ----------
        section("emptyList-basic");
        List<String> emptyList = Collections.emptyList();
        System.out.println("isEmpty -> " + emptyList.isEmpty() + "，size -> " + emptyList.size());
        System.out.println("new ArrayList<>(emptyList).isEmpty -> " + new ArrayList<String>(emptyList).isEmpty());
        try {
            emptyList.add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }
        try {
            emptyList.addAll(Arrays.asList("x"));
        } catch (UnsupportedOperationException e) {
            System.out.println("addAll -> " + e.getClass().getSimpleName());
        }

        // ---------- emptyListIterator ----------
        section("emptyListIterator-basic");
        ListIterator<String> listIterator = Collections.emptyListIterator();
        System.out.println("hasNext -> " + listIterator.hasNext() + "，hasPrevious -> " + listIterator.hasPrevious());
        System.out.println("nextIndex -> " + listIterator.nextIndex() + "，previousIndex -> " + listIterator.previousIndex());
        try {
            listIterator.next();
        } catch (NoSuchElementException e) {
            System.out.println("next -> " + e.getClass().getSimpleName());
        }
        try {
            listIterator.previous();
        } catch (NoSuchElementException e) {
            System.out.println("previous -> " + e.getClass().getSimpleName());
        }
        try {
            listIterator.remove();
        } catch (IllegalStateException e) {
            System.out.println("remove -> " + e.getClass().getSimpleName());
        }
        try {
            listIterator.set("x");
        } catch (IllegalStateException e) {
            System.out.println("set -> " + e.getClass().getSimpleName());
        }
        try {
            listIterator.add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> " + e.getClass().getSimpleName());
        }

        // ---------- emptyMap ----------
        section("emptyMap-basic");
        Map<String, Integer> emptyMap = Collections.emptyMap();
        System.out.println("isEmpty -> " + emptyMap.isEmpty() + "，size -> " + emptyMap.size());
        System.out.println("get(\"x\") -> " + emptyMap.get("x") + "，containsKey -> " + emptyMap.containsKey("x"));
        try {
            emptyMap.put("x", 1);
        } catch (UnsupportedOperationException e) {
            System.out.println("put -> " + e.getClass().getSimpleName());
        }

        // ---------- 类页总览 ----------
        section("class-overview");
        List<Integer> scores = new ArrayList<Integer>(Arrays.asList(50, 70, 90));
        Collections.addAll(scores, 60, 80);
        Collections.sort(scores);
        System.out.println("排序后 -> " + scores);
        System.out.println("90 的下标 -> " + Collections.binarySearch(scores, 90));
        Queue<String> lifo = Collections.asLifoQueue(new ArrayDeque<String>());
        lifo.add("先入");
        lifo.add("后入");
        System.out.println("LIFO 出队 -> " + lifo.poll());
        System.out.println("emptyList -> " + Collections.emptyList());
        System.out.println("两集合不相交 -> " + Collections.disjoint(scores, Arrays.asList(1, 2)));
    }
}

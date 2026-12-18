import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import java.util.TreeSet;

/** TreeSet 的构造、增删查、导航查找、视图与迭代示例 */
public class TreeSetJob043 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        TreeSet<String> overview = new TreeSet<>();
        overview.add("pear");
        overview.add("apple");
        overview.add("banana");
        overview.add("apple");
        System.out.println("自动去重并升序 -> " + overview);
        System.out.println("first -> " + overview.first() + "，last -> " + overview.last() + "，size -> " + overview.size());
        System.out.println("contains(\"pear\") -> " + overview.contains("pear"));

        section("constructors-natural");
        TreeSet<String> natural = new TreeSet<>();
        natural.add("banana");
        natural.add("apple");
        natural.add("cherry");
        System.out.println("自然顺序 -> " + natural);
        System.out.println("comparator() -> " + natural.comparator());

        section("constructors-comparator");
        TreeSet<String> byLength = new TreeSet<>(Comparator.comparingInt(String::length));
        byLength.add("ccc");
        byLength.add("a");
        byLength.add("bb");
        System.out.println("按长度排序 -> " + byLength);
        System.out.println("comparator() 非 null -> " + (byLength.comparator() != null));
        TreeSet<String> descending = new TreeSet<>(Collections.reverseOrder());
        descending.add("a");
        descending.add("c");
        descending.add("b");
        System.out.println("逆序比较器 -> " + descending);

        section("constructors-collection");
        List<String> source = Arrays.asList("b", "a", "c", "a");
        TreeSet<String> fromList = new TreeSet<>(source);
        System.out.println("从集合构造（去重并排序） -> " + fromList);
        try {
            new TreeSet<String>((java.util.Collection<String>) null);
        } catch (NullPointerException ex) {
            System.out.println("源集合为 null -> " + ex.getClass().getSimpleName());
        }
        List<Object> mixed = Arrays.<Object>asList(1, "two");
        try {
            new TreeSet<Object>(mixed);
        } catch (ClassCastException ex) {
            System.out.println("元素彼此不可比较 -> " + ex.getClass().getSimpleName());
        }

        section("constructors-sortedset");
        TreeSet<String> descSource = new TreeSet<>(Collections.reverseOrder());
        descSource.add("a");
        descSource.add("c");
        descSource.add("b");
        TreeSet<String> copy = new TreeSet<>(descSource);
        System.out.println("沿用源集合顺序 -> " + copy);
        System.out.println("沿用同一个比较器 -> " + (copy.comparator() == descSource.comparator()));
        try {
            new TreeSet<String>((SortedSet<String>) null);
        } catch (NullPointerException ex) {
            System.out.println("源有序集合为 null -> " + ex.getClass().getSimpleName());
        }

        section("add-basic");
        TreeSet<Integer> added = new TreeSet<>();
        System.out.println("首次 add(3) -> " + added.add(3));
        System.out.println("重复 add(3) -> " + added.add(3));
        added.add(1);
        added.add(2);
        System.out.println("按自然顺序存放 -> " + added);
        try {
            added.add(null);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序下加 null -> " + ex.getClass().getSimpleName());
        }

        section("add-errors");
        TreeSet<Object> incompatible = new TreeSet<>();
        incompatible.add("a");
        try {
            incompatible.add(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("加不可比较的元素 -> " + ex.getClass().getSimpleName());
        }

        section("addAll-basic");
        TreeSet<Integer> target = new TreeSet<>();
        System.out.println("addAll 新元素 -> " + target.addAll(Arrays.asList(3, 1, 2)));
        System.out.println("结果 -> " + target);
        System.out.println("addAll 已存在元素 -> " + target.addAll(Arrays.asList(2, 3)));
        System.out.println("addAll 空集合 -> " + target.addAll(Collections.<Integer>emptyList()));
        System.out.println("最终 -> " + target);
        try {
            target.addAll(null);
        } catch (NullPointerException ex) {
            System.out.println("源集合为 null -> " + ex.getClass().getSimpleName());
        }

        section("addAll-null-element");
        TreeSet<Integer> nullElems = new TreeSet<>();
        try {
            nullElems.addAll(Arrays.asList(1, null));
        } catch (NullPointerException ex) {
            System.out.println("集合含 null -> " + ex.getClass().getSimpleName());
        }

        section("ceiling-basic");
        TreeSet<Integer> ceil = new TreeSet<>();
        ceil.add(10);
        ceil.add(20);
        ceil.add(30);
        ceil.add(40);
        System.out.println("ceiling(25) -> " + ceil.ceiling(25));
        System.out.println("ceiling(20) 精确命中 -> " + ceil.ceiling(20));
        System.out.println("ceiling(5) -> " + ceil.ceiling(5));
        System.out.println("ceiling(50) 无更大元素 -> " + ceil.ceiling(50));
        System.out.println("空集合 ceiling(10) -> " + new TreeSet<Integer>().ceiling(10));

        section("ceiling-errors");
        TreeSet<Integer> ceilErr = new TreeSet<>();
        ceilErr.add(1);
        try {
            ceilErr.ceiling(null);
        } catch (NullPointerException ex) {
            System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> ceilMixed = new TreeSet<>();
        ceilMixed.add("a");
        try {
            ceilMixed.ceiling(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }

        section("clear-basic");
        TreeSet<String> cleared = new TreeSet<>();
        cleared.add("a");
        cleared.add("b");
        System.out.println("clear 前 size -> " + cleared.size());
        cleared.clear();
        System.out.println("clear 后 size -> " + cleared.size() + "，isEmpty -> " + cleared.isEmpty());
        cleared.clear();
        System.out.println("对空集合再 clear -> " + cleared.size());
        cleared.add("c");
        System.out.println("clear 后仍可使用 -> " + cleared);

        section("clone-basic");
        TreeSet<String> cloneOrig = new TreeSet<>();
        String keyA = new String("a");
        cloneOrig.add(keyA);
        cloneOrig.add("b");
        @SuppressWarnings("unchecked")
        TreeSet<String> cloneCopy = (TreeSet<String>) cloneOrig.clone();
        System.out.println("是不同对象 -> " + (cloneCopy != cloneOrig));
        System.out.println("内容相等 -> " + cloneCopy.equals(cloneOrig));
        System.out.println("仍是 TreeSet -> " + (cloneCopy instanceof TreeSet));
        cloneCopy.add("c");
        System.out.println("改副本后原集合 -> " + cloneOrig);
        System.out.println("副本 -> " + cloneCopy);
        System.out.println("元素对象本身未克隆 -> " + (cloneCopy.first() == keyA));
        TreeSet<String> descOrig = new TreeSet<>(Collections.reverseOrder());
        descOrig.add("a");
        descOrig.add("b");
        @SuppressWarnings("unchecked")
        TreeSet<String> descClone = (TreeSet<String>) descOrig.clone();
        System.out.println("副本保留比较器 -> " + (descClone.comparator() == descOrig.comparator()));
        System.out.println("副本顺序 -> " + descClone);

        section("comparator-basic");
        TreeSet<Integer> naturalSet = new TreeSet<>();
        System.out.println("自然顺序 comparator() -> " + naturalSet.comparator());
        Comparator<Integer> reverse = Collections.reverseOrder();
        TreeSet<Integer> customSet = new TreeSet<>(reverse);
        customSet.add(1);
        customSet.add(3);
        customSet.add(2);
        System.out.println("自定义比较器 -> " + customSet);
        System.out.println("返回构造时传入的比较器 -> " + (customSet.comparator() == reverse));

        section("contains-basic");
        TreeSet<String> contained = new TreeSet<>();
        contained.add("apple");
        contained.add("banana");
        System.out.println("contains(\"apple\") -> " + contained.contains("apple"));
        System.out.println("contains(\"cherry\") -> " + contained.contains("cherry"));
        System.out.println("空集合 contains(\"apple\") -> " + new TreeSet<String>().contains("apple"));
        try {
            contained.contains(null);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序下 contains(null) -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> containedMixed = new TreeSet<>();
        containedMixed.add("a");
        try {
            containedMixed.contains(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }

        section("descendingIterator-basic");
        TreeSet<Integer> descIterSet = new TreeSet<>();
        descIterSet.addAll(Arrays.asList(1, 2, 3));
        Iterator<Integer> it = descIterSet.descendingIterator();
        StringBuilder order = new StringBuilder();
        while (it.hasNext()) {
            order.append(it.next());
            if (it.hasNext()) {
                order.append(", ");
            }
        }
        System.out.println("降序迭代 -> " + order);
        Iterator<Integer> removeIt = descIterSet.descendingIterator();
        removeIt.next();
        removeIt.remove();
        System.out.println("用迭代器移除首个（最大）元素后 -> " + descIterSet);

        section("descendingSet-basic");
        TreeSet<Integer> descOrigSet = new TreeSet<>();
        descOrigSet.addAll(Arrays.asList(1, 2, 3, 4));
        NavigableSet<Integer> descView = descOrigSet.descendingSet();
        System.out.println("descendingSet() -> " + descView);
        System.out.println("first() 是最大值 -> " + descView.first());
        descView.add(0);
        System.out.println("向降序视图加 0 后原集合 -> " + descOrigSet);
        descOrigSet.remove(4);
        System.out.println("原集合删 4 后视图 -> " + descView);
        System.out.println("两次反转回到原顺序 -> " + descView.descendingSet());

        section("first-basic");
        TreeSet<String> firstSet = new TreeSet<>();
        firstSet.add("b");
        firstSet.add("a");
        firstSet.add("c");
        System.out.println("first() -> " + firstSet.first());
        try {
            new TreeSet<String>().first();
        } catch (NoSuchElementException ex) {
            System.out.println("空集合 first() -> " + ex.getClass().getSimpleName());
        }

        section("floor-basic");
        TreeSet<Integer> floorSet = new TreeSet<>();
        floorSet.add(10);
        floorSet.add(20);
        floorSet.add(30);
        floorSet.add(40);
        System.out.println("floor(25) -> " + floorSet.floor(25));
        System.out.println("floor(20) 精确命中 -> " + floorSet.floor(20));
        System.out.println("floor(5) 无更小元素 -> " + floorSet.floor(5));
        System.out.println("floor(50) -> " + floorSet.floor(50));

        section("floor-errors");
        TreeSet<Integer> floorErr = new TreeSet<>();
        floorErr.add(1);
        try {
            floorErr.floor(null);
        } catch (NullPointerException ex) {
            System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> floorMixed = new TreeSet<>();
        floorMixed.add("a");
        try {
            floorMixed.floor(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }

        section("headSet-basic");
        TreeSet<Integer> headOrig = new TreeSet<>();
        headOrig.addAll(Arrays.asList(10, 20, 30, 40));
        System.out.println("headSet(30) -> " + headOrig.headSet(30));
        System.out.println("headSet(30, true) -> " + headOrig.headSet(30, true));
        System.out.println("headSet(5) -> " + headOrig.headSet(5));
        NavigableSet<Integer> headView = headOrig.headSet(30, true);
        headView.remove(20);
        System.out.println("从视图移除 20 后原集合 -> " + headOrig);
        try {
            headOrig.headSet(30, true).add(40);
        } catch (IllegalArgumentException ex) {
            System.out.println("向视图加入范围外元素 -> " + ex.getClass().getSimpleName());
        }

        section("headSet-errors");
        TreeSet<Integer> headErr = new TreeSet<>();
        headErr.add(1);
        try {
            headErr.headSet(null);
        } catch (NullPointerException ex) {
            System.out.println("toElement 为 null -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> headMixed = new TreeSet<>();
        headMixed.add("a");
        try {
            headMixed.headSet(Integer.valueOf(1)).first();
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Integer> restricted = new TreeSet<>();
        restricted.addAll(Arrays.asList(1, 2, 3, 4, 5));
        SortedSet<Integer> head = restricted.headSet(3);
        try {
            head.headSet(4);
        } catch (IllegalArgumentException ex) {
            System.out.println("在有界视图上取超范围 headSet -> " + ex.getClass().getSimpleName());
        }

        section("higher-basic");
        TreeSet<Integer> higherSet = new TreeSet<>();
        higherSet.add(10);
        higherSet.add(20);
        higherSet.add(30);
        higherSet.add(40);
        System.out.println("higher(25) -> " + higherSet.higher(25));
        System.out.println("higher(20) 严格更大 -> " + higherSet.higher(20));
        System.out.println("higher(5) -> " + higherSet.higher(5));
        System.out.println("higher(40) 无更大元素 -> " + higherSet.higher(40));

        section("higher-errors");
        TreeSet<Integer> higherErr = new TreeSet<>();
        higherErr.add(1);
        try {
            higherErr.higher(null);
        } catch (NullPointerException ex) {
            System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> higherMixed = new TreeSet<>();
        higherMixed.add("a");
        try {
            higherMixed.higher(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }

        section("isEmpty-basic");
        TreeSet<String> emptyCheck = new TreeSet<>();
        System.out.println("新建 isEmpty() -> " + emptyCheck.isEmpty());
        emptyCheck.add("x");
        System.out.println("加入元素后 -> " + emptyCheck.isEmpty());
        emptyCheck.clear();
        System.out.println("清空后 -> " + emptyCheck.isEmpty());

        section("iterator-basic");
        TreeSet<String> iterSet = new TreeSet<>();
        iterSet.addAll(Arrays.asList("banana", "apple", "cherry"));
        Iterator<String> iter = iterSet.iterator();
        StringBuilder asc = new StringBuilder();
        while (iter.hasNext()) {
            asc.append(iter.next());
            if (iter.hasNext()) {
                asc.append(", ");
            }
        }
        System.out.println("升序迭代 -> " + asc);
        Iterator<String> removeIter = iterSet.iterator();
        removeIter.next();
        removeIter.remove();
        System.out.println("用迭代器移除首个元素后 -> " + iterSet);
        Iterator<String> failFast = iterSet.iterator();
        iterSet.add("date");
        try {
            failFast.next();
        } catch (ConcurrentModificationException ex) {
            System.out.println("迭代期间修改集合 -> " + ex.getClass().getSimpleName());
        }

        section("last-basic");
        TreeSet<String> lastSet = new TreeSet<>();
        lastSet.add("b");
        lastSet.add("a");
        lastSet.add("c");
        System.out.println("last() -> " + lastSet.last());
        try {
            new TreeSet<String>().last();
        } catch (NoSuchElementException ex) {
            System.out.println("空集合 last() -> " + ex.getClass().getSimpleName());
        }

        section("lower-basic");
        TreeSet<Integer> lowerSet = new TreeSet<>();
        lowerSet.add(10);
        lowerSet.add(20);
        lowerSet.add(30);
        lowerSet.add(40);
        System.out.println("lower(25) -> " + lowerSet.lower(25));
        System.out.println("lower(20) 严格更小 -> " + lowerSet.lower(20));
        System.out.println("lower(10) 无更小元素 -> " + lowerSet.lower(10));
        System.out.println("lower(50) -> " + lowerSet.lower(50));

        section("lower-errors");
        TreeSet<Integer> lowerErr = new TreeSet<>();
        lowerErr.add(1);
        try {
            lowerErr.lower(null);
        } catch (NullPointerException ex) {
            System.out.println("null 参数 -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> lowerMixed = new TreeSet<>();
        lowerMixed.add("a");
        try {
            lowerMixed.lower(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }

        section("pollFirst-basic");
        TreeSet<Integer> pollFirstSet = new TreeSet<>();
        pollFirstSet.addAll(Arrays.asList(3, 1, 2));
        System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
        System.out.println("移除后 -> " + pollFirstSet);
        System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
        System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
        System.out.println("空集合 pollFirst() -> " + pollFirstSet.pollFirst());
        System.out.println("仍为空 -> " + pollFirstSet.isEmpty());

        section("pollLast-basic");
        TreeSet<Integer> pollLastSet = new TreeSet<>();
        pollLastSet.addAll(Arrays.asList(3, 1, 2));
        System.out.println("pollLast() -> " + pollLastSet.pollLast());
        System.out.println("移除后 -> " + pollLastSet);
        System.out.println("pollLast() -> " + pollLastSet.pollLast());
        System.out.println("pollLast() -> " + pollLastSet.pollLast());
        System.out.println("空集合 pollLast() -> " + pollLastSet.pollLast());

        section("remove-basic");
        TreeSet<String> removeSet = new TreeSet<>();
        removeSet.addAll(Arrays.asList("a", "b", "c"));
        System.out.println("remove(\"b\") -> " + removeSet.remove("b"));
        System.out.println("remove(\"z\") 不存在 -> " + removeSet.remove("z"));
        System.out.println("移除后 -> " + removeSet);
        try {
            removeSet.remove(null);
        } catch (NullPointerException ex) {
            System.out.println("自然顺序下 remove(null) -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> removeMixed = new TreeSet<>();
        removeMixed.add("a");
        try {
            removeMixed.remove(Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("不可比较的类型 -> " + ex.getClass().getSimpleName());
        }

        section("size-basic");
        TreeSet<String> sized = new TreeSet<>();
        System.out.println("初始 size -> " + sized.size());
        sized.add("a");
        sized.add("b");
        sized.add("a");
        System.out.println("加 3 次（1 次重复）后 size -> " + sized.size());
        sized.remove("a");
        System.out.println("移除 1 个后 size -> " + sized.size());
        sized.clear();
        System.out.println("清空后 size -> " + sized.size());
    }
}

import java.util.Arrays;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/** SortedSet 的排序比较器、首尾元素、范围视图与 spliterator 示例（job081） */
public class SortedSetJob081 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        SortedSet<String> names = new TreeSet<>(Arrays.asList("carol", "alice", "bob"));
        System.out.println("TreeSet 自然排序 -> " + names);
        System.out.println("first() -> " + names.first() + "，last() -> " + names.last());
        System.out.println("headSet(\"bob\") -> " + names.headSet("bob"));
        System.out.println("tailSet(\"bob\") -> " + names.tailSet("bob"));
        System.out.println("subSet(\"alice\", \"carol\") -> " + names.subSet("alice", "carol"));

        section("comparator-basic");
        SortedSet<String> natural = new TreeSet<>(Arrays.asList("b", "a", "c"));
        System.out.println("自然顺序 comparator() -> " + natural.comparator());
        SortedSet<String> ci = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        ci.addAll(Arrays.asList("Banana", "apple", "Cherry"));
        System.out.println("忽略大小写 -> " + ci);
        System.out.println("comparator() 就是传入的比较器 -> " + (ci.comparator() == String.CASE_INSENSITIVE_ORDER));
        SortedSet<String> reversed = new TreeSet<>(Collections.reverseOrder());
        reversed.addAll(Arrays.asList("b", "a", "c"));
        System.out.println("逆序 -> " + reversed);
        System.out.println("逆序 first() -> " + reversed.first() + "，last() -> " + reversed.last());

        section("first-basic");
        SortedSet<Integer> firstScores = new TreeSet<>(Arrays.asList(30, 10, 20));
        System.out.println("first() -> " + firstScores.first());
        SortedSet<Integer> firstReversed = new TreeSet<>(Collections.reverseOrder());
        firstReversed.addAll(Arrays.asList(10, 20, 30));
        System.out.println("逆序集 first() -> " + firstReversed.first());
        try {
            new TreeSet<Integer>().first();
        } catch (NoSuchElementException ex) {
            System.out.println("空集 first() -> " + ex.getClass().getName());
        }

        section("last-basic");
        SortedSet<Integer> lastScores = new TreeSet<>(Arrays.asList(30, 10, 20));
        System.out.println("last() -> " + lastScores.last());
        SortedSet<Integer> lastReversed = new TreeSet<>(Collections.reverseOrder());
        lastReversed.addAll(Arrays.asList(10, 20, 30));
        System.out.println("逆序集 last() -> " + lastReversed.last());
        try {
            new TreeSet<Integer>().last();
        } catch (NoSuchElementException ex) {
            System.out.println("空集 last() -> " + ex.getClass().getName());
        }

        section("headSet-basic");
        SortedSet<Integer> headBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        SortedSet<Integer> head = headBase.headSet(30);
        System.out.println("headSet(30)，不含 30 -> " + head);
        head.add(25);
        System.out.println("视图里加 25 -> " + head + "，原集合 -> " + headBase);
        headBase.add(15);
        System.out.println("原集合里加 15 -> 视图 " + head);
        try {
            head.add(30);
        } catch (IllegalArgumentException ex) {
            System.out.println("往视图加 30 -> " + ex.getClass().getSimpleName());
        }
        SortedSet<String> headNulls = new TreeSet<>();
        headNulls.add("a");
        try {
            headNulls.headSet(null);
        } catch (NullPointerException ex) {
            System.out.println("headSet(null) -> " + ex.getClass().getSimpleName());
        }

        section("tailSet-basic");
        SortedSet<Integer> tailBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        SortedSet<Integer> tail = tailBase.tailSet(30);
        System.out.println("tailSet(30)，含 30 -> " + tail);
        tail.remove(40);
        System.out.println("视图里移除 40 -> 视图 " + tail + "，原集合 -> " + tailBase);
        tailBase.add(60);
        System.out.println("原集合里加 60 -> 视图 " + tail);
        try {
            tail.add(20);
        } catch (IllegalArgumentException ex) {
            System.out.println("往视图加 20 -> " + ex.getClass().getSimpleName());
        }

        section("subSet-basic");
        SortedSet<Integer> subBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        SortedSet<Integer> sub = subBase.subSet(20, 50);
        System.out.println("subSet(20, 50)，左闭右开 -> " + sub);
        System.out.println("from == to -> " + subBase.subSet(30, 30));
        sub.add(35);
        System.out.println("视图里加 35 -> 视图 " + sub + "，原集合 -> " + subBase);
        try {
            sub.add(50);
        } catch (IllegalArgumentException ex) {
            System.out.println("往视图加 50 -> " + ex.getClass().getSimpleName());
        }
        try {
            subBase.subSet(40, 20);
        } catch (IllegalArgumentException ex) {
            System.out.println("from > to -> " + ex.getClass().getSimpleName());
        }
        SortedSet<Object> mixed = new TreeSet<>();
        mixed.add(10);
        try {
            mixed.subSet(10, "z");
        } catch (ClassCastException ex) {
            System.out.println("不可比较的端点 -> " + ex.getClass().getSimpleName());
        }

        section("spliterator-basic");
        SortedSet<String> spSet = new TreeSet<>(Arrays.asList("b", "c", "a"));
        Spliterator<String> sp = spSet.spliterator();
        System.out.println("DISTINCT -> " + sp.hasCharacteristics(Spliterator.DISTINCT));
        System.out.println("SORTED -> " + sp.hasCharacteristics(Spliterator.SORTED));
        System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
        System.out.println("estimateSize() -> " + sp.estimateSize());
        System.out.println("getComparator() 自然顺序 -> " + sp.getComparator());
        System.out.println("遍历结果 -> " + StreamSupport.stream(spSet.spliterator(), false).collect(Collectors.toList()));
        SortedSet<String> spReversed = new TreeSet<>(Collections.reverseOrder());
        spReversed.addAll(Arrays.asList("a", "b", "c"));
        Spliterator<String> rsp = spReversed.spliterator();
        System.out.println("逆序集 getComparator() 非空 -> " + (rsp.getComparator() != null));
        System.out.println("逆序集遍历 -> " + StreamSupport.stream(rsp, false).collect(Collectors.toList()));
    }
}

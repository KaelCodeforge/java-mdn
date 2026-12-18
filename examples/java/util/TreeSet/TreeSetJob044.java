import java.util.Arrays;
import java.util.Collections;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.TreeSet;

/** TreeSet 的 spliterator、subSet、tailSet 示例 */
public class TreeSetJob044 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("spliterator-basic");
        TreeSet<String> set = new TreeSet<>(Arrays.asList("banana", "apple", "cherry"));
        Spliterator<String> sp = set.spliterator();
        System.out.println("SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
        System.out.println("DISTINCT -> " + sp.hasCharacteristics(Spliterator.DISTINCT));
        System.out.println("SORTED -> " + sp.hasCharacteristics(Spliterator.SORTED));
        System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("estimateSize -> " + sp.estimateSize());
        System.out.println("getExactSizeIfKnown -> " + sp.getExactSizeIfKnown());
        System.out.println("自然顺序 getComparator -> " + sp.getComparator());
        StringBuilder first = new StringBuilder();
        boolean advanced = sp.tryAdvance(first::append);
        System.out.println("tryAdvance 成功 -> " + advanced + "，取到 -> " + first + "，estimateSize -> " + sp.estimateSize());
        StringBuilder rest = new StringBuilder();
        sp.forEachRemaining(s -> rest.append(s).append(" "));
        System.out.println("forEachRemaining -> " + rest.toString().trim());
        TreeSet<Integer> desc = new TreeSet<>(Collections.reverseOrder());
        desc.addAll(Arrays.asList(1, 3, 2));
        Spliterator<Integer> descSp = desc.spliterator();
        System.out.println("逆序集合 comparator 非 null -> " + (descSp.getComparator() != null));
        System.out.println("逆序 comparator.compare(1, 2) > 0 -> " + (descSp.getComparator().compare(1, 2) > 0));
        Spliterator<String> emptySp = new TreeSet<String>().spliterator();
        System.out.println("空集合 estimateSize -> " + emptySp.estimateSize() + "，tryAdvance -> " + emptySp.tryAdvance(s -> { }));

        section("subSet-basic");
        TreeSet<Integer> base = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50));
        SortedSet<Integer> sub = base.subSet(20, 50);
        System.out.println("subSet(20, 50) -> " + sub);
        System.out.println("subSet(30, 30) 两端相等 -> " + base.subSet(30, 30));
        NavigableSet<Integer> nav = base.subSet(20, false, 50, true);
        System.out.println("subSet(20, false, 50, true) -> " + nav);
        System.out.println("四参两端都包含 -> " + base.subSet(20, true, 30, true));
        NavigableSet<Integer> view = base.subSet(20, true, 40, true);
        view.add(25);
        System.out.println("向视图加 25 后原集合 -> " + base);
        base.remove(30);
        System.out.println("从原集合删 30 后视图 -> " + view);
        view.remove(40);
        System.out.println("从视图删 40 后原集合 -> " + base);
        try {
            view.add(10);
        } catch (IllegalArgumentException ex) {
            System.out.println("向视图加范围外元素 -> " + ex.getClass().getSimpleName());
        }

        section("subSet-errors");
        TreeSet<Integer> subErr = new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5));
        try {
            subErr.subSet(null, 3);
        } catch (NullPointerException ex) {
            System.out.println("fromElement 为 null -> " + ex.getClass().getSimpleName());
        }
        try {
            subErr.subSet(4, 2);
        } catch (IllegalArgumentException ex) {
            System.out.println("fromElement 大于 toElement -> " + ex.getClass().getSimpleName());
        }
        SortedSet<Integer> bounded = subErr.subSet(2, 5);
        try {
            bounded.subSet(1, 3);
        } catch (IllegalArgumentException ex) {
            System.out.println("在有界视图上取超范围子集 -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> subMixed = new TreeSet<>();
        subMixed.add("a");
        try {
            subMixed.subSet("a", Integer.valueOf(1));
        } catch (ClassCastException ex) {
            System.out.println("端点类型不可比较 -> " + ex.getClass().getSimpleName());
        }

        section("tailSet-basic");
        TreeSet<Integer> tailBase = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
        SortedSet<Integer> tail = tailBase.tailSet(30);
        System.out.println("tailSet(30) -> " + tail);
        System.out.println("tailSet(30, false) -> " + tailBase.tailSet(30, false));
        NavigableSet<Integer> tailInclusive = tailBase.tailSet(30, true);
        System.out.println("tailSet(30, true) -> " + tailInclusive);
        System.out.println("tailSet(50) 超出最大值 -> " + tailBase.tailSet(50));
        tailInclusive.add(35);
        System.out.println("向视图加 35 后原集合 -> " + tailBase);
        tailBase.remove(40);
        System.out.println("原集合删 40 后视图 -> " + tailInclusive);
        try {
            tailInclusive.add(10);
        } catch (IllegalArgumentException ex) {
            System.out.println("向视图加范围外元素 -> " + ex.getClass().getSimpleName());
        }

        section("tailSet-errors");
        TreeSet<Integer> tailErr = new TreeSet<>(Arrays.asList(1, 2, 3, 4, 5));
        try {
            tailErr.tailSet(null);
        } catch (NullPointerException ex) {
            System.out.println("fromElement 为 null -> " + ex.getClass().getSimpleName());
        }
        SortedSet<Integer> boundedTail = tailErr.tailSet(2);
        System.out.println("tailSet(2) -> " + boundedTail);
        try {
            boundedTail.tailSet(0);
        } catch (IllegalArgumentException ex) {
            System.out.println("在有界视图上取超范围 tailSet -> " + ex.getClass().getSimpleName());
        }
        TreeSet<Object> tailMixed = new TreeSet<>();
        tailMixed.add("a");
        try {
            tailMixed.tailSet(Integer.valueOf(1)).first();
        } catch (ClassCastException ex) {
            System.out.println("端点类型不可比较 -> " + ex.getClass().getSimpleName());
        }
    }
}

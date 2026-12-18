import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import java.util.TreeSet;

/** NavigableSet 的导航查找、范围视图与双向遍历示例（job067） */
public class NavigableSetJob067 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static NavigableSet<Integer> setOf(Integer... values) {
        return new TreeSet<>(Arrays.asList(values));
    }

    public static void main(String[] args) {
        section("class-overview");
        NavigableSet<Integer> scores = new TreeSet<>(Arrays.asList(55, 70, 85, 92));
        System.out.println("scores -> " + scores);
        System.out.println("ceiling(75) -> " + scores.ceiling(75) + "，floor(75) -> " + scores.floor(75));
        System.out.println("higher(85) -> " + scores.higher(85) + "，lower(85) -> " + scores.lower(85));
        System.out.println("descendingSet() -> " + scores.descendingSet());
        System.out.println("headSet(85) -> " + scores.headSet(85) + "，tailSet(85) -> " + scores.tailSet(85));
        System.out.println("pollFirst() -> " + scores.pollFirst() + "，pollLast() -> " + scores.pollLast());
        System.out.println("剩余 -> " + scores);

        section("ceiling-basic");
        NavigableSet<Integer> ceilingSet = setOf(10, 20, 30, 40);
        System.out.println("ceiling(25) -> " + ceilingSet.ceiling(25));
        System.out.println("ceiling(20) -> " + ceilingSet.ceiling(20));
        System.out.println("ceiling(50) -> " + ceilingSet.ceiling(50));
        NavigableSet<Integer> ceilingEmpty = new TreeSet<>();
        System.out.println("空集 ceiling(1) -> " + ceilingEmpty.ceiling(1));
        try {
            ceilingSet.ceiling(null);
        } catch (NullPointerException e) {
            System.out.println("ceiling(null) -> " + e.getClass().getSimpleName());
        }
        NavigableSet<Object> ceilingMixed = new TreeSet<>();
        ceilingMixed.add(10);
        try {
            ceilingMixed.ceiling("a");
        } catch (ClassCastException e) {
            System.out.println("与不可比较类型比较 -> " + e.getClass().getSimpleName());
        }

        section("floor-basic");
        NavigableSet<Integer> floorSet = setOf(10, 20, 30, 40);
        System.out.println("floor(25) -> " + floorSet.floor(25));
        System.out.println("floor(20) -> " + floorSet.floor(20));
        System.out.println("floor(5) -> " + floorSet.floor(5));
        System.out.println("空集 floor(1) -> " + new TreeSet<Integer>().floor(1));

        section("higher-basic");
        NavigableSet<Integer> higherSet = setOf(10, 20, 30, 40);
        System.out.println("higher(20) -> " + higherSet.higher(20));
        System.out.println("higher(25) -> " + higherSet.higher(25));
        System.out.println("higher(40) -> " + higherSet.higher(40));
        System.out.println("higher(5) -> " + higherSet.higher(5));

        section("lower-basic");
        NavigableSet<Integer> lowerSet = setOf(10, 20, 30, 40);
        System.out.println("lower(20) -> " + lowerSet.lower(20));
        System.out.println("lower(25) -> " + lowerSet.lower(25));
        System.out.println("lower(10) -> " + lowerSet.lower(10));
        System.out.println("lower(50) -> " + lowerSet.lower(50));

        section("pollFirst-basic");
        NavigableSet<Integer> pollFirstSet = setOf(10, 20, 30);
        System.out.println("pollFirst() -> " + pollFirstSet.pollFirst());
        System.out.println("剩余 -> " + pollFirstSet);
        System.out.println("空集 pollFirst() -> " + new TreeSet<Integer>().pollFirst());

        section("pollLast-basic");
        NavigableSet<Integer> pollLastSet = setOf(10, 20, 30);
        System.out.println("pollLast() -> " + pollLastSet.pollLast());
        System.out.println("剩余 -> " + pollLastSet);
        System.out.println("空集 pollLast() -> " + new TreeSet<Integer>().pollLast());

        section("iterator-ascending");
        NavigableSet<Integer> iterSet = setOf(30, 10, 40, 20);
        StringBuilder iterOrder = new StringBuilder();
        for (Iterator<Integer> it = iterSet.iterator(); it.hasNext(); ) {
            iterOrder.append(it.next()).append(' ');
        }
        System.out.println("iterator 顺序 -> " + iterOrder.toString().trim());

        section("descendingIterator-descending");
        NavigableSet<Integer> descIterSet = setOf(30, 10, 40, 20);
        StringBuilder descIterOrder = new StringBuilder();
        for (Iterator<Integer> it = descIterSet.descendingIterator(); it.hasNext(); ) {
            descIterOrder.append(it.next()).append(' ');
        }
        System.out.println("descendingIterator 顺序 -> " + descIterOrder.toString().trim());
        System.out.println("与 descendingSet().iterator() 一致 -> "
                + descIterSet.descendingSet().iterator().next().equals(40));

        section("descendingSet-view");
        NavigableSet<Integer> descBase = setOf(10, 20, 30);
        NavigableSet<Integer> descView = descBase.descendingSet();
        System.out.println("descendingSet() -> " + descView);
        descView.add(15);
        System.out.println("向逆序视图加 15 后原集合 -> " + descBase);
        descBase.remove(20);
        System.out.println("原集合删 20 后逆序视图 -> " + descView);
        System.out.println("逆序视图的 first() -> " + descView.first());
        System.out.println("descendingSet().descendingSet() 与 s 相等 -> "
                + descBase.descendingSet().descendingSet().equals(descBase));
        NavigableSet<String> descByLength = new TreeSet<>(Comparator.comparingInt(String::length));
        descByLength.add("aa");
        descByLength.add("bbbb");
        System.out.println("自定义比较器的逆序视图 -> " + descByLength.descendingSet());

        section("subSet-basic");
        NavigableSet<Integer> subBase = setOf(10, 20, 30, 40, 50);
        SortedSet<Integer> sub = subBase.subSet(20, 40);
        System.out.println("subSet(20, 40) -> " + sub);
        sub.remove(30);
        System.out.println("从视图删 30 后原集合 -> " + subBase);
        subBase.add(30);
        System.out.println("原集合加回 30 后视图 -> " + sub);
        sub.add(25);
        System.out.println("向视图加 25 后原集合 -> " + subBase);

        section("subSet-exclusive");
        NavigableSet<Integer> subExBase = setOf(10, 20, 30, 40, 50);
        System.out.println("subSet(20, false, 40, true) -> " + subExBase.subSet(20, false, 40, true));
        System.out.println("subSet(20, true, 40, false) -> " + subExBase.subSet(20, true, 40, false));
        System.out.println("两端相同且都包含 -> " + subExBase.subSet(30, true, 30, true));
        System.out.println("两端相同、默认不含上界 -> " + subExBase.subSet(30, 30));

        section("subSet-errors");
        NavigableSet<Integer> subErr = setOf(10, 20, 30);
        try {
            subErr.subSet(30, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("from > to -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            subErr.subSet(10, 30).add(30);
        } catch (IllegalArgumentException e) {
            System.out.println("向视图插入范围外元素 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("headSet-basic");
        NavigableSet<Integer> headBase = setOf(10, 20, 30, 40);
        SortedSet<Integer> head = headBase.headSet(30);
        System.out.println("headSet(30) -> " + head);
        head.add(25);
        System.out.println("向视图加 25 后原集合 -> " + headBase);
        headBase.add(28);
        System.out.println("原集合加 28 后视图 -> " + head);

        section("headSet-inclusive");
        NavigableSet<Integer> headIncBase = setOf(10, 20, 30, 40);
        System.out.println("headSet(30) -> " + headIncBase.headSet(30));
        System.out.println("headSet(30, true) -> " + headIncBase.headSet(30, true));
        System.out.println("headSet(10, false) -> " + headIncBase.headSet(10, false));
        System.out.println("headSet(5, true) -> " + headIncBase.headSet(5, true));

        section("headSet-errors");
        NavigableSet<Integer> headErr = setOf(10, 20, 30);
        try {
            headErr.headSet(20).add(20);
        } catch (IllegalArgumentException e) {
            System.out.println("向 headSet(20) 视图插入 20 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            headErr.headSet(null, true);
        } catch (NullPointerException e) {
            System.out.println("headSet(null, true) -> " + e.getClass().getSimpleName());
        }

        section("tailSet-basic");
        NavigableSet<Integer> tailBase = setOf(10, 20, 30, 40);
        SortedSet<Integer> tail = tailBase.tailSet(30);
        System.out.println("tailSet(30) -> " + tail);
        tail.add(50);
        System.out.println("向视图加 50 后原集合 -> " + tailBase);
        tailBase.remove(40);
        System.out.println("原集合删 40 后视图 -> " + tail);

        section("tailSet-inclusive");
        NavigableSet<Integer> tailIncBase = setOf(10, 20, 30, 40);
        System.out.println("tailSet(30) -> " + tailIncBase.tailSet(30));
        System.out.println("tailSet(30, false) -> " + tailIncBase.tailSet(30, false));
        System.out.println("tailSet(40, true) -> " + tailIncBase.tailSet(40, true));
        System.out.println("tailSet(50, true) -> " + tailIncBase.tailSet(50, true));

        section("tailSet-errors");
        NavigableSet<Integer> tailErr = setOf(10, 20, 30);
        try {
            tailErr.tailSet(20).add(10);
        } catch (IllegalArgumentException e) {
            System.out.println("向 tailSet(20) 视图插入 10 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            tailErr.tailSet(null);
        } catch (NullPointerException e) {
            System.out.println("tailSet(null) -> " + e.getClass().getSimpleName());
        }
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;
import java.util.function.UnaryOperator;

public class VectorOps {
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class CuttableVector<E> extends Vector<E> {
        void cut(int fromIndex, int toIndex) {
            removeRange(fromIndex, toIndex);
        }
    }

    public static void main(String[] args) {
        section("insertElementAt-basic");
        Vector<String> v1 = new Vector<>();
        v1.add("A");
        v1.add("C");
        v1.insertElementAt("B", 1);
        System.out.println("插入到中间: " + v1);
        v1.insertElementAt("D", v1.size());
        System.out.println("插到末尾等于追加: " + v1);

        section("insertElementAt-out-of-range");
        try {
            v1.insertElementAt("E", 99);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("isEmpty-basic");
        Vector<String> v2 = new Vector<>();
        System.out.println("新建为空: " + v2.isEmpty());
        v2.add("x");
        System.out.println("加入元素后: " + v2.isEmpty());
        v2.removeAllElements();
        System.out.println("清空后: " + v2.isEmpty());

        section("iterator-basic");
        Vector<String> v3 = new Vector<>(Arrays.asList("one", "two", "three"));
        Iterator<String> it = v3.iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next()).append(' ');
        }
        System.out.println("顺序遍历: " + sb.toString().trim());
        it = v3.iterator();
        it.next();
        it.remove();
        System.out.println("迭代器 remove 后: " + v3);

        section("iterator-fail-fast");
        Iterator<String> bad = v3.iterator();
        v3.add("four");
        try {
            bad.next();
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("结构修改后迭代: " + e.getClass().getSimpleName());
        }

        section("lastElement-basic");
        Vector<String> v4 = new Vector<>(Arrays.asList("first", "middle", "last"));
        System.out.println("最后一个: " + v4.lastElement());

        section("lastElement-empty");
        try {
            new Vector<String>().lastElement();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("空向量抛: " + e.getClass().getSimpleName());
        }

        section("lastIndexOf-basic");
        Vector<String> v5 = new Vector<>(Arrays.asList("a", "b", "a", "c", "a"));
        System.out.println("最后出现 a 的下标: " + v5.lastIndexOf("a"));
        System.out.println("不存在的 z: " + v5.lastIndexOf("z"));
        System.out.println("从下标 3 向前找 a: " + v5.lastIndexOf("a", 3));
        System.out.println("从下标 0 向前找 a: " + v5.lastIndexOf("a", 0));

        section("lastIndexOf-out-of-range");
        try {
            v5.lastIndexOf("a", 5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("listIterator-basic");
        Vector<String> v6 = new Vector<>(Arrays.asList("a", "b", "c"));
        ListIterator<String> li = v6.listIterator();
        li.next();
        li.set("A");
        li.add("b2");
        System.out.println("set 与 add 后: " + v6);
        System.out.println("反向: " + li.previous() + ", " + li.previous());

        section("listIterator-index");
        Vector<String> v7 = new Vector<>(Arrays.asList("x", "y", "z"));
        ListIterator<String> fromOne = v7.listIterator(1);
        System.out.println("初始 previous 返回下标 0: " + fromOne.previous());
        System.out.println("接着 next 返回: " + fromOne.next() + "、" + fromOne.next());

        section("listIterator-index-out-of-range");
        try {
            v7.listIterator(10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("remove-object");
        Vector<String> v8 = new Vector<>(Arrays.asList("a", "b", "a"));
        System.out.println("remove(Object) 返回: " + v8.remove("a") + "，剩余: " + v8);
        System.out.println("再删不存在的: " + v8.remove("z") + "，剩余: " + v8);

        section("remove-index");
        Vector<String> v9 = new Vector<>(Arrays.asList("a", "b", "c"));
        String removed = v9.remove(1);
        System.out.println("remove(int) 返回被删元素: " + removed + "，剩余: " + v9);

        section("remove-index-out-of-range");
        try {
            v9.remove(5);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("removeAll-basic");
        Vector<String> v10 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
        boolean changed1 = v10.removeAll(Arrays.asList("b", "d", "z"));
        System.out.println("removeAll 返回: " + changed1 + "，剩余: " + v10);
        boolean changed2 = v10.removeAll(Collections.singletonList("z"));
        System.out.println("没有可删时返回: " + changed2 + "，剩余: " + v10);

        section("removeAll-null");
        try {
            v10.removeAll(null);
        } catch (NullPointerException e) {
            System.out.println("传入 null 抛: " + e.getClass().getSimpleName());
        }

        section("removeAllElements-basic");
        Vector<String> v11 = new Vector<>(Arrays.asList("a", "b", "c"));
        v11.removeAllElements();
        System.out.println("清空后 size: " + v11.size() + "，内容: " + v11);

        section("removeElement-basic");
        Vector<String> v12 = new Vector<>(Arrays.asList("a", "b", "a"));
        System.out.println("删第一个 a: " + v12.removeElement("a") + "，剩余: " + v12);
        System.out.println("删不存在的 z: " + v12.removeElement("z") + "，剩余: " + v12);

        section("removeElementAt-basic");
        Vector<String> v13 = new Vector<>(Arrays.asList("a", "b", "c"));
        v13.removeElementAt(0);
        System.out.println("删下标 0 后: " + v13 + "，size: " + v13.size());

        section("removeElementAt-out-of-range");
        try {
            v13.removeElementAt(3);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("removeIf-basic");
        Vector<Integer> v14 = new Vector<>(Arrays.asList(1, 2, 3, 4, 5, 6));
        boolean removedEven = v14.removeIf(n -> n % 2 == 0);
        System.out.println("removeIf 返回: " + removedEven + "，剩余: " + v14);
        boolean noMore = v14.removeIf(n -> n % 2 == 0);
        System.out.println("再删返回: " + noMore + "，剩余: " + v14);

        section("removeIf-null");
        try {
            v14.removeIf(null);
        } catch (NullPointerException e) {
            System.out.println("filter 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("removeRange-basic");
        CuttableVector<String> v15 = new CuttableVector<>();
        v15.addAll(Arrays.asList("a", "b", "c", "d", "e"));
        v15.cut(1, 4);
        System.out.println("删 [1, 4) 后: " + v15);
        v15.cut(1, 1);
        System.out.println("空区间无变化: " + v15);

        section("replaceAll-basic");
        Vector<String> v16 = new Vector<>(Arrays.asList("a", "b", "c"));
        v16.replaceAll(s -> s.toUpperCase());
        System.out.println("转大写后: " + v16);
        UnaryOperator<String> addBang = s -> s + "!";
        v16.replaceAll(addBang);
        System.out.println("追加感叹号后: " + v16);

        section("replaceAll-null");
        try {
            v16.replaceAll(null);
        } catch (NullPointerException e) {
            System.out.println("operator 为 null 抛: " + e.getClass().getSimpleName());
        }

        section("retainAll-basic");
        Vector<String> v17 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
        boolean kept = v17.retainAll(Arrays.asList("b", "d", "z"));
        System.out.println("retainAll 返回: " + kept + "，剩余: " + v17);
        boolean unchanged = v17.retainAll(Arrays.asList("b", "d"));
        System.out.println("没有变化时返回: " + unchanged + "，剩余: " + v17);

        section("retainAll-null");
        try {
            v17.retainAll(null);
        } catch (NullPointerException e) {
            System.out.println("传入 null 抛: " + e.getClass().getSimpleName());
        }

        section("set-basic");
        Vector<String> v18 = new Vector<>(Arrays.asList("a", "b", "c"));
        String old = v18.set(1, "B");
        System.out.println("set 返回旧值: " + old + "，现在是: " + v18);

        section("set-out-of-range");
        try {
            v18.set(3, "x");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("setElementAt-basic");
        Vector<String> v19 = new Vector<>(Arrays.asList("a", "b", "c"));
        v19.setElementAt("Z", 2);
        System.out.println("替换下标 2 后: " + v19);

        section("setElementAt-out-of-range");
        try {
            v19.setElementAt("x", 3);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("下标越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        section("setSize-grow");
        Vector<String> v20 = new Vector<>(Arrays.asList("a", "b"));
        v20.setSize(4);
        System.out.println("扩容后 size: " + v20.size() + "，内容: " + v20);

        section("setSize-shrink");
        Vector<String> v21 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
        v21.setSize(2);
        System.out.println("缩容后 size: " + v21.size() + "，内容: " + v21);

        section("setSize-negative");
        try {
            v21.setSize(-1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("负数抛: " + e.getClass().getSimpleName());
        }

        section("size-basic");
        Vector<String> v22 = new Vector<>();
        System.out.println("初始 size: " + v22.size());
        v22.add("a");
        v22.add("b");
        System.out.println("添加两个后 size: " + v22.size());

        section("sort-natural");
        Vector<String> v23 = new Vector<>(Arrays.asList("banana", "apple", "cherry"));
        v23.sort(null);
        System.out.println("自然排序: " + v23);

        section("sort-comparator");
        Vector<String> v24 = new Vector<>(Arrays.asList("bb", "a", "ccc", "dd"));
        v24.sort((x, y) -> Integer.compare(x.length(), y.length()));
        System.out.println("按长度排序: " + v24);
        List<String> comparatorCheck = new ArrayList<>(v24);
        comparatorCheck.sort((x, y) -> Integer.compare(x.length(), y.length()));
        System.out.println("与 List.sort 结果一致: " + comparatorCheck);

        section("spliterator-basic");
        Vector<String> v25 = new Vector<>(Arrays.asList("a", "b", "c", "d"));
        Spliterator<String> sp = v25.spliterator();
        System.out.println("SIZED: " + sp.hasCharacteristics(Spliterator.SIZED)
                + "，SUBSIZED: " + sp.hasCharacteristics(Spliterator.SUBSIZED)
                + "，ORDERED: " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("estimateSize: " + sp.estimateSize());
        Spliterator<String> half = sp.trySplit();
        System.out.println("前半 estimateSize: " + (half == null ? -1 : half.estimateSize()) + "，后半 estimateSize: " + sp.estimateSize());

        section("spliterator-advance");
        Vector<String> v26 = new Vector<>(Arrays.asList("x", "y", "z"));
        Spliterator<String> sp2 = v26.spliterator();
        StringBuilder seen = new StringBuilder();
        sp2.tryAdvance(s -> seen.append(s));
        System.out.println("tryAdvance 一个: " + seen);
        sp2.forEachRemaining(s -> seen.append(s));
        System.out.println("forEachRemaining 后: " + seen);

        section("subList-basic");
        Vector<String> v27 = new Vector<>(Arrays.asList("a", "b", "c", "d", "e"));
        List<String> sub = v27.subList(1, 4);
        System.out.println("子列表 [1, 4): " + sub);
        sub.set(0, "B");
        System.out.println("改子列表影响原列表: " + v27);
        sub.clear();
        System.out.println("清空子列表后原列表: " + v27);

        section("subList-empty-and-errors");
        Vector<String> v28 = new Vector<>(Arrays.asList("a", "b", "c"));
        System.out.println("空子列表: " + v28.subList(1, 1));
        try {
            v28.subList(2, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("fromIndex > toIndex 抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }
        try {
            v28.subList(0, 5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("toIndex 越界抛: " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }
    }
}

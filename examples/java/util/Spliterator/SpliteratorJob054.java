import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

public class SpliteratorJob054 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        {
        List<String> names = new ArrayList<String>(Arrays.asList("alice", "bob", "carol", "dave"));
        Spliterator<String> sp = names.spliterator();
        System.out.println("初始 estimateSize=" + sp.estimateSize()
                + "，hasCharacteristics(ORDERED | SIZED)="
                + sp.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED));
        Spliterator<String> prefix = sp.trySplit();
        List<String> prefixItems = new ArrayList<String>();
        prefix.forEachRemaining(prefixItems::add);
        List<String> restItems = new ArrayList<String>();
        sp.forEachRemaining(restItems::add);
        System.out.println("trySplit 分出的前缀 -> " + prefixItems + "，原 Spliterator 剩余 -> " + restItems);
        }

        section("class-parallel");
        {
        List<Integer> numbers = new ArrayList<Integer>();
        for (int i = 1; i <= 8; i++) {
            numbers.add(i);
        }
        Spliterator<Integer> sp = numbers.spliterator();
        Spliterator<Integer> left = sp.trySplit();
        Spliterator<Integer> partA = left.trySplit();
        Spliterator<Integer> partC = sp.trySplit();
        List<Integer> a = new ArrayList<Integer>();
        partA.forEachRemaining(a::add);
        List<Integer> b = new ArrayList<Integer>();
        left.forEachRemaining(b::add);
        List<Integer> c = new ArrayList<Integer>();
        partC.forEachRemaining(c::add);
        List<Integer> d = new ArrayList<Integer>();
        sp.forEachRemaining(d::add);
        System.out.println("连续 trySplit 切成四段 -> " + a + "、" + b + "、" + c + "、" + d);
        }

        section("ORDERED-basic");
        {
        Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "b", "c")).spliterator();
        System.out.println("ArrayList 的 spliterator 是否 ORDERED -> " + listSp.hasCharacteristics(Spliterator.ORDERED));
        List<String> visited = new ArrayList<String>();
        listSp.forEachRemaining(visited::add);
        System.out.println("按相遇顺序遍历 -> " + visited);
        Spliterator<String> linkedSp = new LinkedHashSet<String>(Arrays.asList("c", "a", "b")).spliterator();
        System.out.println("LinkedHashSet 的 spliterator 是否 ORDERED -> " + linkedSp.hasCharacteristics(Spliterator.ORDERED));
        List<String> linkedVisited = new ArrayList<String>();
        linkedSp.forEachRemaining(linkedVisited::add);
        System.out.println("LinkedHashSet 按插入顺序遍历 -> " + linkedVisited);
        Spliterator<String> hashSp = new HashSet<String>(Arrays.asList("a", "b", "c")).spliterator();
        System.out.println("HashSet 的 spliterator 是否 ORDERED -> " + hashSp.hasCharacteristics(Spliterator.ORDERED));
        }

        section("DISTINCT-basic");
        {
        Spliterator<String> setSp = new HashSet<String>(Arrays.asList("a", "b", "a")).spliterator();
        System.out.println("HashSet 是否 DISTINCT -> " + setSp.hasCharacteristics(Spliterator.DISTINCT));
        Spliterator<String> treeSp = new TreeSet<String>(Arrays.asList("b", "a")).spliterator();
        System.out.println("TreeSet 是否 DISTINCT -> " + treeSp.hasCharacteristics(Spliterator.DISTINCT));
        Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "a")).spliterator();
        System.out.println("ArrayList 是否 DISTINCT -> " + listSp.hasCharacteristics(Spliterator.DISTINCT));
        }

        section("SORTED-basic");
        {
        TreeSet<Integer> sorted = new TreeSet<Integer>(Arrays.asList(3, 1, 2));
        Spliterator<Integer> sortedSp = sorted.spliterator();
        System.out.println("TreeSet 是否 SORTED -> " + sortedSp.hasCharacteristics(Spliterator.SORTED));
        System.out.println("报告 SORTED 的 spliterator 也报告 ORDERED -> " + sortedSp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("自然排序时 getComparator() -> " + sortedSp.getComparator());
        TreeSet<String> byLength = new TreeSet<String>(Comparator.comparingInt(String::length));
        byLength.add("bbb");
        byLength.add("a");
        Spliterator<String> cmpSp = byLength.spliterator();
        System.out.println("指定比较器时 getComparator() 就是它 -> " + (cmpSp.getComparator() == byLength.comparator()));
        System.out.println("TreeSet 单元素 list 的 spliterator 是否 SORTED -> "
                + new TreeSet<Integer>(Arrays.asList(1)).spliterator().hasCharacteristics(Spliterator.SORTED));
        Spliterator<Integer> listSp = new ArrayList<Integer>(Arrays.asList(1, 2, 3)).spliterator();
        System.out.println("ArrayList 是否 SORTED -> " + listSp.hasCharacteristics(Spliterator.SORTED));
        }

        section("SIZED-basic");
        {
        List<String> list = new ArrayList<String>(Arrays.asList("x", "y", "z"));
        Spliterator<String> sized = list.spliterator();
        System.out.println("ArrayList 是否 SIZED -> " + sized.hasCharacteristics(Spliterator.SIZED)
                + "，estimateSize=" + sized.estimateSize()
                + "，getExactSizeIfKnown=" + sized.getExactSizeIfKnown());
        sized.tryAdvance(v -> { });
        System.out.println("消费一个后 estimateSize=" + sized.estimateSize());
        Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(list.iterator(), Spliterator.ORDERED);
        System.out.println("spliteratorUnknownSize 是否 SIZED -> " + unknown.hasCharacteristics(Spliterator.SIZED)
                + "，estimateSize=" + unknown.estimateSize());
        }

        section("SUBSIZED-basic");
        {
        Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "b", "c", "d")).spliterator();
        System.out.println("ArrayList 是否 SUBSIZED -> " + listSp.hasCharacteristics(Spliterator.SUBSIZED));
        Spliterator<String> prefix = listSp.trySplit();
        System.out.println("分出的子 Spliterator 是否 SIZED -> " + prefix.hasCharacteristics(Spliterator.SIZED)
                + "，是否 SUBSIZED -> " + prefix.hasCharacteristics(Spliterator.SUBSIZED));
        Spliterator<String> hashSp = new HashSet<String>(Arrays.asList("a", "b", "c")).spliterator();
        System.out.println("HashSet 是否 SIZED -> " + hashSp.hasCharacteristics(Spliterator.SIZED)
                + "，是否 SUBSIZED -> " + hashSp.hasCharacteristics(Spliterator.SUBSIZED));
        }

        section("NONNULL-basic");
        {
        String[] names = {"a", "b"};
        Spliterator<String> nonNull = Spliterators.spliterator(names, Spliterator.NONNULL | Spliterator.ORDERED);
        System.out.println("带 NONNULL 特征创建 -> " + nonNull.hasCharacteristics(Spliterator.NONNULL));
        Spliterator<String> plain = Spliterators.spliterator(names, Spliterator.ORDERED);
        System.out.println("未声明 NONNULL -> " + plain.hasCharacteristics(Spliterator.NONNULL));
        Queue<String> queue = new ConcurrentLinkedQueue<String>(Arrays.asList("x", "y"));
        Spliterator<String> queueSp = queue.spliterator();
        System.out.println("ConcurrentLinkedQueue 是否 NONNULL -> " + queueSp.hasCharacteristics(Spliterator.NONNULL));
        }

        section("IMMUTABLE-basic");
        {
        String[] data = {"a", "b"};
        Spliterator<String> immutable = Spliterators.spliterator(data, Spliterator.IMMUTABLE);
        System.out.println("声明 IMMUTABLE 的 spliterator -> " + immutable.hasCharacteristics(Spliterator.IMMUTABLE));
        List<String> copy = new CopyOnWriteArrayList<String>(Arrays.asList("a", "b"));
        System.out.println("CopyOnWriteArrayList 的 spliterator 是否 IMMUTABLE -> "
                + copy.spliterator().hasCharacteristics(Spliterator.IMMUTABLE));
        System.out.println("ArrayList 的 spliterator 是否 IMMUTABLE -> "
                + new ArrayList<String>(Arrays.asList("a")).spliterator().hasCharacteristics(Spliterator.IMMUTABLE));
        }

        section("CONCURRENT-basic");
        {
        ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<String>(Arrays.asList("a", "b", "c"));
        Spliterator<String> sp = queue.spliterator();
        System.out.println("ConcurrentLinkedQueue 是否 CONCURRENT -> " + sp.hasCharacteristics(Spliterator.CONCURRENT));
        System.out.println("同时是否 SIZED -> " + sp.hasCharacteristics(Spliterator.SIZED));
        Spliterator<String> marked = Spliterators.spliterator(new String[]{"a"}, Spliterator.CONCURRENT);
        System.out.println("显式标记 CONCURRENT 的 spliterator -> " + marked.hasCharacteristics(Spliterator.CONCURRENT));
        System.out.println("ArrayList 是否 CONCURRENT -> "
                + new ArrayList<String>().spliterator().hasCharacteristics(Spliterator.CONCURRENT));
        }

        section("characteristics-basic");
        {
        Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a", "b")).spliterator();
        int c = listSp.characteristics();
        System.out.println("ArrayList 含 ORDERED -> " + ((c & Spliterator.ORDERED) != 0));
        System.out.println("ArrayList 含 SIZED -> " + ((c & Spliterator.SIZED) != 0));
        System.out.println("ArrayList 含 SUBSIZED -> " + ((c & Spliterator.SUBSIZED) != 0));
        System.out.println("ArrayList 含 DISTINCT -> " + ((c & Spliterator.DISTINCT) != 0));
        System.out.println("重复调用结果一致 -> " + (listSp.characteristics() == c));
        TreeSet<String> set = new TreeSet<String>(Arrays.asList("b", "a"));
        Spliterator<String> setSp = set.spliterator();
        System.out.println("TreeSet 同时含 ORDERED/DISTINCT/SORTED/SIZED -> "
                + setSp.hasCharacteristics(Spliterator.ORDERED | Spliterator.DISTINCT | Spliterator.SORTED | Spliterator.SIZED));
        }

        section("estimateSize-basic");
        {
        Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b", "c", "d")).spliterator();
        System.out.println("初始 estimateSize() -> " + sp.estimateSize());
        sp.tryAdvance(v -> { });
        System.out.println("tryAdvance 一次后 -> " + sp.estimateSize());
        Spliterator<String> prefix = sp.trySplit();
        System.out.println("trySplit 后：原 spliterator -> " + sp.estimateSize() + "，分出的 -> " + prefix.estimateSize());
        Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(
                new ArrayList<String>(Arrays.asList("a", "b")).iterator(), 0);
        System.out.println("未知大小（spliteratorUnknownSize）-> " + unknown.estimateSize());
        }

        section("getExactSizeIfKnown-basic");
        {
        Spliterator<String> sized = new ArrayList<String>(Arrays.asList("a", "b", "c")).spliterator();
        System.out.println("SIZED 的 spliterator -> " + sized.getExactSizeIfKnown());
        sized.tryAdvance(v -> { });
        System.out.println("消费一个后 -> " + sized.getExactSizeIfKnown());
        Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(
                new ArrayList<String>(Arrays.asList("a", "b")).iterator(), 0);
        System.out.println("非 SIZED 的 spliterator -> " + unknown.getExactSizeIfKnown());
        System.out.println("此时 estimateSize() -> " + unknown.estimateSize());
        }

        section("hasCharacteristics-basic");
        {
        Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b")).spliterator();
        System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("ORDERED | SIZED -> " + sp.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED));
        System.out.println("ORDERED | DISTINCT（DISTINCT 不在）-> "
                + sp.hasCharacteristics(Spliterator.ORDERED | Spliterator.DISTINCT));
        System.out.println("0（空组合）-> " + sp.hasCharacteristics(0));
        }

        section("getComparator-basic");
        {
        TreeSet<Integer> natural = new TreeSet<Integer>(Arrays.asList(3, 1, 2));
        Spliterator<Integer> naturalSp = natural.spliterator();
        System.out.println("自然排序 SORTED -> " + naturalSp.hasCharacteristics(Spliterator.SORTED)
                + "，getComparator() -> " + naturalSp.getComparator());
        TreeSet<String> reversed = new TreeSet<String>(Collections.reverseOrder());
        reversed.add("a");
        reversed.add("b");
        Spliterator<String> reversedSp = reversed.spliterator();
        System.out.println("自定义比较器 SORTED -> " + reversedSp.hasCharacteristics(Spliterator.SORTED)
                + "，getComparator() == Collections.reverseOrder() -> "
                + (reversedSp.getComparator() == Collections.reverseOrder()));
        Spliterator<String> listSp = new ArrayList<String>(Arrays.asList("a")).spliterator();
        try {
            listSp.getComparator();
        } catch (IllegalStateException ex) {
            System.out.println("非 SORTED 调用 getComparator() -> IllegalStateException，消息 " + ex.getMessage());
        }
        }

        section("tryAdvance-basic");
        {
        Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b", "c")).spliterator();
        List<String> items = new ArrayList<String>();
        List<String> steps = new ArrayList<String>();
        while (sp.tryAdvance(items::add)) {
            steps.add("取到 " + items.get(items.size() - 1) + "，剩余 estimateSize=" + sp.estimateSize());
        }
        System.out.println("每次 tryAdvance -> " + steps);
        System.out.println("耗尽后 tryAdvance 返回 false，已收集 -> " + items);
        Spliterator<String> emptySp = Spliterators.emptySpliterator();
        List<String> single = new ArrayList<String>();
        System.out.println("空 spliterator 第一次 tryAdvance -> " + emptySp.tryAdvance(single::add));
        try {
            new ArrayList<String>(Arrays.asList("a")).spliterator().tryAdvance(null);
        } catch (NullPointerException ex) {
            System.out.println("action 为 null -> NullPointerException");
        }
        }

        section("forEachRemaining-basic");
        {
        List<String> seen = new ArrayList<String>();
        Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b", "c", "d")).spliterator();
        sp.tryAdvance(seen::add);
        sp.forEachRemaining(seen::add);
        System.out.println("先 tryAdvance 一个再 forEachRemaining -> " + seen);
        sp.forEachRemaining(seen::add);
        System.out.println("耗尽后再 forEachRemaining 不重复 -> " + seen);
        try {
            new ArrayList<String>(Arrays.asList("a")).spliterator().forEachRemaining(null);
        } catch (NullPointerException ex) {
            System.out.println("action 为 null -> NullPointerException");
        }
        }

        section("trySplit-basic");
        {
        List<String> source = new ArrayList<String>(Arrays.asList("a", "b", "c", "d", "e", "f"));
        Spliterator<String> sp = source.spliterator();
        Spliterator<String> prefix = sp.trySplit();
        System.out.println("原 Spliterator 的 estimateSize() -> " + sp.estimateSize()
                + "，分出的前缀 -> " + prefix.estimateSize());
        List<String> left = new ArrayList<String>();
        prefix.forEachRemaining(left::add);
        List<String> right = new ArrayList<String>();
        sp.forEachRemaining(right::add);
        System.out.println("分出的覆盖前缀 -> " + left + "，原 Spliterator 覆盖剩余 -> " + right);
        Spliterator<String> one = new ArrayList<String>(Arrays.asList("x")).spliterator();
        System.out.println("只剩一个元素时 trySplit() -> " + one.trySplit());
        Spliterator<String> empty = Spliterators.emptySpliterator();
        System.out.println("空 spliterator 的 trySplit() -> " + empty.trySplit());
        }

        section("OfPrimitive-basic");
        {
        Spliterator.OfInt intSp = Arrays.spliterator(new int[]{1, 2, 3});
        Spliterator.OfPrimitive<Integer, IntConsumer, Spliterator.OfInt> asPrimitive = intSp;
        Spliterator<Integer> asSpliterator = asPrimitive;
        System.out.println("OfInt 赋给 OfPrimitive 再赋给 Spliterator<T> -> " + (asSpliterator != null));
        int[] sum = {0};
        asPrimitive.tryAdvance((IntConsumer) v -> sum[0] += v);
        System.out.println("tryAdvance 用 IntConsumer 消费一个 -> " + sum[0]);
        Spliterator.OfInt prefix = asPrimitive.trySplit();
        List<Integer> prefixItems = new ArrayList<Integer>();
        prefix.forEachRemaining((IntConsumer) v -> prefixItems.add(v));
        List<Integer> restItems = new ArrayList<Integer>();
        asPrimitive.forEachRemaining((IntConsumer) v -> restItems.add(v));
        System.out.println("trySplit() 返回 OfInt：前缀 -> " + prefixItems + "，剩余 -> " + restItems);
        }

        section("OfInt-basic");
        {
        Spliterator.OfInt sp = Arrays.spliterator(new int[]{10, 20, 30, 40});
        List<Integer> taken = new ArrayList<Integer>();
        boolean has = sp.tryAdvance((IntConsumer) v -> taken.add(v));
        System.out.println("tryAdvance 返回 " + has + "，取到 -> " + taken);
        Spliterator.OfInt prefix = sp.trySplit();
        List<Integer> prefixItems = new ArrayList<Integer>();
        prefix.forEachRemaining((IntConsumer) v -> prefixItems.add(v));
        List<Integer> restItems = new ArrayList<Integer>();
        sp.forEachRemaining((IntConsumer) v -> restItems.add(v));
        System.out.println("trySplit 前缀 -> " + prefixItems + "，剩余 -> " + restItems);
        System.out.println("含 SIZED | SUBSIZED | ORDERED -> "
                + sp.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED | Spliterator.ORDERED));
        Spliterator.OfInt boxed = Arrays.spliterator(new int[]{1, 2});
        List<Integer> boxedItems = new ArrayList<Integer>();
        boxed.tryAdvance((Consumer<Integer>) v -> boxedItems.add(v));
        System.out.println("用 Consumer<Integer> 重载（装箱）-> " + boxedItems);
        try {
            Arrays.spliterator(new int[]{1}).tryAdvance((IntConsumer) null);
        } catch (NullPointerException ex) {
            System.out.println("IntConsumer 为 null -> NullPointerException");
        }
        }

        section("OfLong-basic");
        {
        Spliterator.OfLong sp = Arrays.spliterator(new long[]{1L, 2L, 3L});
        long[] sum = {0L};
        boolean has = sp.tryAdvance((LongConsumer) v -> sum[0] += v);
        System.out.println("tryAdvance 返回 " + has + "，第一个值 " + sum[0]);
        sp.forEachRemaining((LongConsumer) v -> sum[0] += v);
        System.out.println("剩余全部消费后总和 -> " + sum[0]);
        Spliterator.OfLong source = Arrays.spliterator(new long[]{10L, 20L, 30L, 40L});
        Spliterator.OfLong prefix = source.trySplit();
        List<Long> prefixItems = new ArrayList<Long>();
        prefix.forEachRemaining((LongConsumer) v -> prefixItems.add(v));
        System.out.println("trySplit 前缀 -> " + prefixItems + "，原 spliterator 剩余 -> " + source.estimateSize());
        }

        section("OfDouble-basic");
        {
        Spliterator.OfDouble sp = Arrays.spliterator(new double[]{1.5, 2.5, 3.0});
        double[] sum = {0.0};
        sp.forEachRemaining((DoubleConsumer) v -> sum[0] += v);
        System.out.println("全部相加 -> " + sum[0]);
        Spliterator.OfDouble source = Arrays.spliterator(new double[]{1.0, 2.0, 3.0, 4.0});
        Spliterator.OfDouble prefix = source.trySplit();
        List<Double> prefixItems = new ArrayList<Double>();
        prefix.forEachRemaining((DoubleConsumer) v -> prefixItems.add(v));
        System.out.println("trySplit 前缀 -> " + prefixItems + "，原 spliterator 剩余 estimateSize=" + source.estimateSize());
        }
    }
}

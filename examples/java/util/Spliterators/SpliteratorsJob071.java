import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/** Spliterators 的成员示例：空 Spliterator、数组/迭代器/集合适配、iterator 转换与抽象基类 */
public class SpliteratorsJob071 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 演示 AbstractSpliterator：只需实现 tryAdvance，trySplit 由基类提供 */
    static class CountingSpliterator extends Spliterators.AbstractSpliterator<Integer> {
        private int next;
        private final int end;

        CountingSpliterator(int from, int to) {
            super(to - from, Spliterator.ORDERED | Spliterator.SIZED);
            this.next = from;
            this.end = to;
        }

        @Override
        public boolean tryAdvance(Consumer<? super Integer> action) {
            if (next >= end) {
                return false;
            }
            action.accept(next++);
            return true;
        }
    }

    /** 演示 AbstractIntSpliterator：只需实现 tryAdvance(IntConsumer) */
    static class IntCountingSpliterator extends Spliterators.AbstractIntSpliterator {
        private int next;
        private final int end;

        IntCountingSpliterator(int from, int to) {
            super(to - from, Spliterator.ORDERED | Spliterator.SIZED);
            this.next = from;
            this.end = to;
        }

        @Override
        public boolean tryAdvance(IntConsumer action) {
            if (next >= end) {
                return false;
            }
            action.accept(next++);
            return true;
        }
    }

    /** 演示 AbstractLongSpliterator：只需实现 tryAdvance(LongConsumer) */
    static class LongCountingSpliterator extends Spliterators.AbstractLongSpliterator {
        private long next;
        private final long end;

        LongCountingSpliterator(long from, long to) {
            super(to - from, Spliterator.ORDERED | Spliterator.SIZED);
            this.next = from;
            this.end = to;
        }

        @Override
        public boolean tryAdvance(LongConsumer action) {
            if (next >= end) {
                return false;
            }
            action.accept(next++);
            return true;
        }
    }

    /** 演示 AbstractDoubleSpliterator：只需实现 tryAdvance(DoubleConsumer) */
    static class DoubleCountingSpliterator extends Spliterators.AbstractDoubleSpliterator {
        private double next;
        private final double end;

        DoubleCountingSpliterator(double from, double to) {
            super((long) (to - from), Spliterator.ORDERED | Spliterator.SIZED);
            this.next = from;
            this.end = to;
        }

        @Override
        public boolean tryAdvance(DoubleConsumer action) {
            if (next >= end) {
                return false;
            }
            action.accept(next++);
            return true;
        }
    }

    public static void main(String[] args) {
        section("overview");
        List<String> overviewList = Arrays.asList("a", "b", "c");
        Spliterator<String> overviewSp = Spliterators.spliterator(overviewList, Spliterator.ORDERED);
        System.out.println("从集合创建: estimateSize=" + overviewSp.estimateSize()
                + "，ORDERED=" + overviewSp.hasCharacteristics(Spliterator.ORDERED));
        List<String> overviewSeen = new ArrayList<String>();
        Spliterators.iterator(overviewSp).forEachRemaining(overviewSeen::add);
        System.out.println("经 Spliterators.iterator 遍历: " + overviewSeen);

        section("empty-spliterator");
        Spliterator<String> empty = Spliterators.emptySpliterator();
        System.out.println("estimateSize: " + empty.estimateSize());
        System.out.println("SIZED|SUBSIZED: " + empty.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
        System.out.println("trySplit: " + empty.trySplit());
        System.out.println("tryAdvance: " + empty.tryAdvance(s -> { }));
        final StringBuilder emptySeen = new StringBuilder();
        empty.forEachRemaining(emptySeen::append);
        System.out.println("forEachRemaining 收集到内容: [" + emptySeen + "]");

        section("empty-int-spliterator");
        Spliterator.OfInt emptyInt = Spliterators.emptyIntSpliterator();
        System.out.println("estimateSize: " + emptyInt.estimateSize());
        System.out.println("SIZED|SUBSIZED: " + emptyInt.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
        System.out.println("trySplit: " + emptyInt.trySplit());
        System.out.println("tryAdvance: " + emptyInt.tryAdvance((int v) -> { }));
        final StringBuilder emptyIntSeen = new StringBuilder();
        emptyInt.forEachRemaining((int v) -> emptyIntSeen.append(v));
        System.out.println("forEachRemaining 收集到内容: [" + emptyIntSeen + "]");

        section("empty-long-spliterator");
        Spliterator.OfLong emptyLong = Spliterators.emptyLongSpliterator();
        System.out.println("estimateSize: " + emptyLong.estimateSize());
        System.out.println("SIZED|SUBSIZED: " + emptyLong.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
        System.out.println("trySplit: " + emptyLong.trySplit());
        System.out.println("tryAdvance: " + emptyLong.tryAdvance((long v) -> { }));
        final StringBuilder emptyLongSeen = new StringBuilder();
        emptyLong.forEachRemaining((long v) -> emptyLongSeen.append(v));
        System.out.println("forEachRemaining 收集到内容: [" + emptyLongSeen + "]");

        section("empty-double-spliterator");
        Spliterator.OfDouble emptyDouble = Spliterators.emptyDoubleSpliterator();
        System.out.println("estimateSize: " + emptyDouble.estimateSize());
        System.out.println("SIZED|SUBSIZED: " + emptyDouble.hasCharacteristics(Spliterator.SIZED | Spliterator.SUBSIZED));
        System.out.println("trySplit: " + emptyDouble.trySplit());
        System.out.println("tryAdvance: " + emptyDouble.tryAdvance((double v) -> { }));
        final StringBuilder emptyDoubleSeen = new StringBuilder();
        emptyDouble.forEachRemaining((double v) -> emptyDoubleSeen.append(v));
        System.out.println("forEachRemaining 收集到内容: [" + emptyDoubleSeen + "]");

        section("iterator");
        List<String> itList = Arrays.asList("alpha", "beta", "gamma");
        Iterator<String> it = Spliterators.iterator(itList.spliterator());
        final StringBuilder itSeen = new StringBuilder();
        while (it.hasNext()) {
            itSeen.append(it.next()).append(';');
        }
        System.out.println("对象迭代器: " + itSeen);
        PrimitiveIterator.OfInt itInt = Spliterators.iterator(
                Spliterators.spliterator(new int[]{1, 2, 3}, Spliterator.ORDERED));
        final StringBuilder intSeen = new StringBuilder();
        while (itInt.hasNext()) {
            intSeen.append(itInt.nextInt()).append(' ');
        }
        System.out.println("OfInt 迭代器: " + intSeen);
        PrimitiveIterator.OfLong itLong = Spliterators.iterator(
                Spliterators.spliterator(new long[]{10L, 20L}, Spliterator.ORDERED));
        System.out.println("OfLong 的 nextLong: " + itLong.nextLong() + "，" + itLong.nextLong());
        PrimitiveIterator.OfDouble itDouble = Spliterators.iterator(
                Spliterators.spliterator(new double[]{1.5, 2.5}, Spliterator.ORDERED));
        System.out.println("OfDouble 的 nextDouble: " + itDouble.nextDouble() + "，" + itDouble.nextDouble());
        Iterator<String> itEmpty = Spliterators.iterator(Spliterators.<String>emptySpliterator());
        System.out.println("空 spliterator 的 hasNext: " + itEmpty.hasNext());
        try {
            itEmpty.next();
        } catch (NoSuchElementException e) {
            System.out.println("空迭代器 next 抛 " + e.getClass().getSimpleName());
        }
        try {
            Spliterators.iterator((Spliterator<String>) null);
        } catch (NullPointerException e) {
            System.out.println("null spliterator 抛 " + e.getClass().getSimpleName());
        }

        section("spliterator-collection");
        List<String> col = new ArrayList<String>(Arrays.asList("x", "y", "z"));
        Spliterator<String> fromCollection = Spliterators.spliterator(col, Spliterator.ORDERED);
        System.out.println("estimateSize: " + fromCollection.estimateSize());
        System.out.println("ORDERED|SIZED|SUBSIZED: "
                + fromCollection.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
        final StringBuilder colSeen = new StringBuilder();
        fromCollection.forEachRemaining(v -> colSeen.append(v).append(','));
        System.out.println("遍历结果: " + colSeen);
        Spliterator<String> concurrent = Spliterators.spliterator(col, Spliterator.CONCURRENT);
        System.out.println("传 CONCURRENT 后报告 SIZED: " + concurrent.hasCharacteristics(Spliterator.SIZED)
                + "，报告 CONCURRENT: " + concurrent.hasCharacteristics(Spliterator.CONCURRENT));
        try {
            Spliterators.spliterator((Collection<String>) null, Spliterator.ORDERED);
        } catch (NullPointerException e) {
            System.out.println("null collection 抛 " + e.getClass().getSimpleName());
        }

        section("spliterator-iterator");
        List<String> iterList = Arrays.asList("a", "b", "c");
        Spliterator<String> fromIterator = Spliterators.spliterator(iterList.iterator(), iterList.size(),
                Spliterator.ORDERED);
        System.out.println("estimateSize: " + fromIterator.estimateSize());
        System.out.println("ORDERED|SIZED|SUBSIZED: "
                + fromIterator.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
        final StringBuilder iterSeen = new StringBuilder();
        fromIterator.forEachRemaining(v -> iterSeen.append(v).append(','));
        System.out.println("遍历结果: " + iterSeen);
        try {
            Spliterators.spliterator((Iterator<String>) null, 0L, Spliterator.ORDERED);
        } catch (NullPointerException e) {
            System.out.println("null iterator 抛 " + e.getClass().getSimpleName());
        }

        section("spliterator-primitive-iterator");
        Spliterator.OfInt fromPi = Spliterators.spliterator(IntStream.range(1, 4).iterator(), 3L, Spliterator.ORDERED);
        System.out.println("OfInt estimateSize: " + fromPi.estimateSize());
        final StringBuilder piSeen = new StringBuilder();
        fromPi.forEachRemaining((int v) -> piSeen.append(v).append(' '));
        System.out.println("OfInt 遍历结果: " + piSeen);
        Spliterator.OfLong fromPl = Spliterators.spliterator(LongStream.of(5L, 6L).iterator(), 2L, Spliterator.ORDERED);
        System.out.println("OfLong estimateSize: " + fromPl.estimateSize());
        final StringBuilder plSeen = new StringBuilder();
        fromPl.forEachRemaining((long v) -> plSeen.append(v).append(' '));
        System.out.println("OfLong 遍历结果: " + plSeen);
        Spliterator.OfDouble fromPd = Spliterators.spliterator(DoubleStream.of(1.5, 2.5).iterator(), 2L,
                Spliterator.ORDERED);
        System.out.println("OfDouble estimateSize: " + fromPd.estimateSize());
        final StringBuilder pdSeen = new StringBuilder();
        fromPd.forEachRemaining((double v) -> pdSeen.append(v).append(' '));
        System.out.println("OfDouble 遍历结果: " + pdSeen);

        section("spliterator-array");
        String[] arr = {"red", "green", "blue"};
        Spliterator<String> fromArray = Spliterators.spliterator(arr, Spliterator.IMMUTABLE | Spliterator.ORDERED);
        System.out.println("estimateSize: " + fromArray.estimateSize());
        System.out.println("ORDERED|IMMUTABLE|SIZED|SUBSIZED: " + fromArray.hasCharacteristics(
                Spliterator.ORDERED | Spliterator.IMMUTABLE | Spliterator.SIZED | Spliterator.SUBSIZED));
        final StringBuilder arrSeen = new StringBuilder();
        fromArray.forEachRemaining(v -> arrSeen.append(v).append(','));
        System.out.println("遍历结果: " + arrSeen);
        try {
            Spliterators.spliterator((String[]) null, 0);
        } catch (NullPointerException e) {
            System.out.println("null array 抛 " + e.getClass().getSimpleName());
        }

        section("spliterator-array-range");
        String[] rangeArr = {"zero", "one", "two", "three"};
        Spliterator<String> range = Spliterators.spliterator(rangeArr, 1, 3, Spliterator.ORDERED);
        System.out.println("estimateSize: " + range.estimateSize());
        final StringBuilder rangeSeen = new StringBuilder();
        range.forEachRemaining(v -> rangeSeen.append(v).append(','));
        System.out.println("遍历区间 [1, 3): " + rangeSeen);
        try {
            Spliterators.spliterator(rangeArr, -1, 3, Spliterator.ORDERED);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("fromIndex 为负抛 " + e.getClass().getSimpleName());
        }
        try {
            Spliterators.spliterator(rangeArr, 3, 2, Spliterator.ORDERED);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("toIndex 小于 fromIndex 抛 " + e.getClass().getSimpleName());
        }
        try {
            Spliterators.spliterator(rangeArr, 0, 5, Spliterator.ORDERED);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("toIndex 超过数组长度抛 " + e.getClass().getSimpleName());
        }

        section("spliterator-array-primitive");
        Spliterator.OfInt ints = Spliterators.spliterator(new int[]{10, 20, 30}, Spliterator.ORDERED);
        System.out.println("OfInt estimateSize: " + ints.estimateSize());
        final StringBuilder intsSeen = new StringBuilder();
        ints.forEachRemaining((int v) -> intsSeen.append(v).append(' '));
        System.out.println("OfInt 遍历: " + intsSeen);
        Spliterator.OfLong longs = Spliterators.spliterator(new long[]{100L, 200L}, Spliterator.ORDERED);
        System.out.println("OfLong estimateSize: " + longs.estimateSize());
        final StringBuilder longsSeen = new StringBuilder();
        longs.forEachRemaining((long v) -> longsSeen.append(v).append(' '));
        System.out.println("OfLong 遍历: " + longsSeen);
        Spliterator.OfDouble doubles = Spliterators.spliterator(new double[]{1.5, 2.5}, Spliterator.ORDERED);
        System.out.println("OfDouble estimateSize: " + doubles.estimateSize());
        final StringBuilder doublesSeen = new StringBuilder();
        doubles.forEachRemaining((double v) -> doublesSeen.append(v).append(' '));
        System.out.println("OfDouble 遍历: " + doublesSeen);

        section("spliterator-array-primitive-range");
        Spliterator.OfInt intRange = Spliterators.spliterator(new int[]{1, 2, 3, 4}, 1, 3, Spliterator.ORDERED);
        System.out.println("OfInt 区间 estimateSize: " + intRange.estimateSize());
        final StringBuilder intRangeSeen = new StringBuilder();
        intRange.forEachRemaining((int v) -> intRangeSeen.append(v).append(' '));
        System.out.println("OfInt 区间遍历: " + intRangeSeen);
        Spliterator.OfLong longRange = Spliterators.spliterator(new long[]{10L, 20L, 30L, 40L}, 1, 3, Spliterator.ORDERED);
        System.out.println("OfLong 区间 estimateSize: " + longRange.estimateSize());
        final StringBuilder longRangeSeen = new StringBuilder();
        longRange.forEachRemaining((long v) -> longRangeSeen.append(v).append(' '));
        System.out.println("OfLong 区间遍历: " + longRangeSeen);
        Spliterator.OfDouble doubleRange = Spliterators.spliterator(new double[]{0.5, 1.5, 2.5, 3.5}, 1, 3,
                Spliterator.ORDERED);
        System.out.println("OfDouble 区间 estimateSize: " + doubleRange.estimateSize());
        final StringBuilder doubleRangeSeen = new StringBuilder();
        doubleRange.forEachRemaining((double v) -> doubleRangeSeen.append(v).append(' '));
        System.out.println("OfDouble 区间遍历: " + doubleRangeSeen);

        section("spliterator-unknown-size");
        List<String> unkList = Arrays.asList("p", "q", "r");
        Spliterator<String> unknown = Spliterators.spliteratorUnknownSize(unkList.iterator(),
                Spliterator.ORDERED | Spliterator.SIZED);
        System.out.println("estimateSize: " + unknown.estimateSize());
        System.out.println("报告 SIZED: " + unknown.hasCharacteristics(Spliterator.SIZED)
                + "，报告 ORDERED: " + unknown.hasCharacteristics(Spliterator.ORDERED));
        final StringBuilder unkSeen = new StringBuilder();
        unknown.forEachRemaining(v -> unkSeen.append(v).append(','));
        System.out.println("遍历结果: " + unkSeen);
        try {
            Spliterators.spliteratorUnknownSize((Iterator<String>) null, 0);
        } catch (NullPointerException e) {
            System.out.println("null iterator 抛 " + e.getClass().getSimpleName());
        }

        section("spliterator-unknown-size-primitive");
        Spliterator.OfInt unkInt = Spliterators.spliteratorUnknownSize(IntStream.range(1, 4).iterator(),
                Spliterator.ORDERED | Spliterator.SIZED);
        System.out.println("OfInt estimateSize: " + unkInt.estimateSize()
                + "，SIZED: " + unkInt.hasCharacteristics(Spliterator.SIZED));
        final StringBuilder unkIntSeen = new StringBuilder();
        unkInt.forEachRemaining((int v) -> unkIntSeen.append(v).append(' '));
        System.out.println("OfInt 遍历: " + unkIntSeen);
        Spliterator.OfLong unkLong = Spliterators.spliteratorUnknownSize(LongStream.of(7L, 8L).iterator(),
                Spliterator.ORDERED);
        System.out.println("OfLong estimateSize: " + unkLong.estimateSize());
        final StringBuilder unkLongSeen = new StringBuilder();
        unkLong.forEachRemaining((long v) -> unkLongSeen.append(v).append(' '));
        System.out.println("OfLong 遍历: " + unkLongSeen);
        Spliterator.OfDouble unkDouble = Spliterators.spliteratorUnknownSize(DoubleStream.of(0.5, 1.5).iterator(),
                Spliterator.ORDERED);
        System.out.println("OfDouble estimateSize: " + unkDouble.estimateSize());
        final StringBuilder unkDoubleSeen = new StringBuilder();
        unkDouble.forEachRemaining((double v) -> unkDoubleSeen.append(v).append(' '));
        System.out.println("OfDouble 遍历: " + unkDoubleSeen);

        section("abstract-spliterator");
        Spliterators.AbstractSpliterator<Integer> counting = new CountingSpliterator(1, 2049);
        System.out.println("estimateSize: " + counting.estimateSize());
        System.out.println("ORDERED|SIZED|SUBSIZED: "
                + counting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
        Spliterator<Integer> countingPrefix = counting.trySplit();
        System.out.println("trySplit 分出: " + (countingPrefix != null ? countingPrefix.estimateSize() : 0)
                + "，原 spliterator 剩余估计: " + counting.estimateSize());
        final long[] countingPrefixSum = {0};
        final int[] countingPrefixCount = {0};
        countingPrefix.forEachRemaining(v -> {
            countingPrefixSum[0] += v;
            countingPrefixCount[0]++;
        });
        final long[] countingRestSum = {0};
        final int[] countingRestCount = {0};
        counting.forEachRemaining(v -> {
            countingRestSum[0] += v;
            countingRestCount[0]++;
        });
        System.out.println("前缀: 个数 " + countingPrefixCount[0] + "，总和 " + countingPrefixSum[0]);
        System.out.println("剩余: 个数 " + countingRestCount[0] + "，总和 " + countingRestSum[0]);

        section("abstract-int-spliterator");
        Spliterators.AbstractIntSpliterator intCounting = new IntCountingSpliterator(1, 2049);
        System.out.println("estimateSize: " + intCounting.estimateSize());
        System.out.println("ORDERED|SIZED|SUBSIZED: "
                + intCounting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
        Spliterator.OfInt intPrefix = intCounting.trySplit();
        System.out.println("trySplit 分出: " + (intPrefix != null ? intPrefix.estimateSize() : 0)
                + "，原 spliterator 剩余估计: " + intCounting.estimateSize());
        final long[] intPrefixSum = {0};
        final int[] intPrefixCount = {0};
        intPrefix.forEachRemaining((int v) -> {
            intPrefixSum[0] += v;
            intPrefixCount[0]++;
        });
        final long[] intRestSum = {0};
        final int[] intRestCount = {0};
        intCounting.forEachRemaining((int v) -> {
            intRestSum[0] += v;
            intRestCount[0]++;
        });
        System.out.println("前缀: 个数 " + intPrefixCount[0] + "，总和 " + intPrefixSum[0]);
        System.out.println("剩余: 个数 " + intRestCount[0] + "，总和 " + intRestSum[0]);

        section("abstract-long-spliterator");
        Spliterators.AbstractLongSpliterator longCounting = new LongCountingSpliterator(1L, 2049L);
        System.out.println("estimateSize: " + longCounting.estimateSize());
        System.out.println("ORDERED|SIZED|SUBSIZED: "
                + longCounting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
        Spliterator.OfLong longPrefix = longCounting.trySplit();
        System.out.println("trySplit 分出: " + (longPrefix != null ? longPrefix.estimateSize() : 0)
                + "，原 spliterator 剩余估计: " + longCounting.estimateSize());
        final long[] longPrefixSum = {0};
        final int[] longPrefixCount = {0};
        longPrefix.forEachRemaining((long v) -> {
            longPrefixSum[0] += v;
            longPrefixCount[0]++;
        });
        final long[] longRestSum = {0};
        final int[] longRestCount = {0};
        longCounting.forEachRemaining((long v) -> {
            longRestSum[0] += v;
            longRestCount[0]++;
        });
        System.out.println("前缀: 个数 " + longPrefixCount[0] + "，总和 " + longPrefixSum[0]);
        System.out.println("剩余: 个数 " + longRestCount[0] + "，总和 " + longRestSum[0]);

        section("abstract-double-spliterator");
        Spliterators.AbstractDoubleSpliterator doubleCounting = new DoubleCountingSpliterator(1.0, 2049.0);
        System.out.println("estimateSize: " + doubleCounting.estimateSize());
        System.out.println("ORDERED|SIZED|SUBSIZED: "
                + doubleCounting.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED));
        Spliterator.OfDouble doublePrefix = doubleCounting.trySplit();
        System.out.println("trySplit 分出: " + (doublePrefix != null ? doublePrefix.estimateSize() : 0)
                + "，原 spliterator 剩余估计: " + doubleCounting.estimateSize());
        final double[] doublePrefixSum = {0};
        final int[] doublePrefixCount = {0};
        doublePrefix.forEachRemaining((double v) -> {
            doublePrefixSum[0] += v;
            doublePrefixCount[0]++;
        });
        final double[] doubleRestSum = {0};
        final int[] doubleRestCount = {0};
        doubleCounting.forEachRemaining((double v) -> {
            doubleRestSum[0] += v;
            doubleRestCount[0]++;
        });
        System.out.println("前缀: 个数 " + doublePrefixCount[0] + "，总和 " + (long) doublePrefixSum[0]);
        System.out.println("剩余: 个数 " + doubleRestCount[0] + "，总和 " + (long) doubleRestSum[0]);
    }
}

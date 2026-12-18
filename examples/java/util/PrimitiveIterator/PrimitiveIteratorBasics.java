import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import java.util.function.IntConsumer;

/** PrimitiveIterator 及 OfInt / OfLong / OfDouble 的示例：原始类型迭代与装箱路径 */
public class PrimitiveIteratorBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class IntRange implements PrimitiveIterator.OfInt {
        private int next;
        private final int end;

        IntRange(int start, int end) {
            this.next = start;
            this.end = end;
        }

        public boolean hasNext() {
            return next < end;
        }

        public int nextInt() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return next++;
        }
    }

    static class LongRange implements PrimitiveIterator.OfLong {
        private long next;
        private final long end;

        LongRange(long start, long end) {
            this.next = start;
            this.end = end;
        }

        public boolean hasNext() {
            return next < end;
        }

        public long nextLong() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return next++;
        }
    }

    static class DoubleRange implements PrimitiveIterator.OfDouble {
        private final double[] values;
        private int index;

        DoubleRange(double... values) {
            this.values = values;
        }

        public boolean hasNext() {
            return index < values.length;
        }

        public double nextDouble() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return values[index++];
        }
    }

    public static void main(String[] args) {
        section("class-demo");
        PrimitiveIterator.OfInt boxed = new IntRange(1, 4);
        final StringBuilder boxedOut = new StringBuilder();
        while (boxed.hasNext()) {
            Integer v = boxed.next();
            boxedOut.append(v).append('(').append(v.getClass().getSimpleName()).append(") ");
        }
        System.out.println("经 Iterator.next() 装箱: " + boxedOut.toString().trim());
        PrimitiveIterator.OfInt primitive = new IntRange(1, 4);
        final StringBuilder primitiveOut = new StringBuilder();
        while (primitive.hasNext()) {
            primitiveOut.append(primitive.nextInt()).append(' ');
        }
        System.out.println("经 nextInt() 不装箱: " + primitiveOut.toString().trim());

        section("of-int");
        PrimitiveIterator.OfInt ints = new IntRange(10, 13);
        System.out.println("nextInt: " + ints.nextInt());
        System.out.println("再取两个: " + ints.nextInt() + ", " + ints.nextInt());
        System.out.println("hasNext: " + ints.hasNext());
        try {
            ints.nextInt();
        } catch (NoSuchElementException e) {
            System.out.println("取完再取: " + e.getClass().getSimpleName());
        }
        PrimitiveIterator.OfInt single = new IntRange(7, 8);
        Integer value = single.next();
        System.out.println("next() 返回: " + value + "，类型 " + value.getClass().getSimpleName());

        section("of-long");
        PrimitiveIterator.OfLong longs = new LongRange(100L, 102L);
        System.out.println("nextLong: " + longs.nextLong());
        System.out.println("下一个: " + longs.nextLong());
        System.out.println("hasNext: " + longs.hasNext());
        Long boxedLong = new LongRange(5L, 6L).next();
        System.out.println("next() 装箱: " + boxedLong + "，类型 " + boxedLong.getClass().getSimpleName());

        section("of-double");
        PrimitiveIterator.OfDouble doubles = new DoubleRange(1.5, 2.25);
        System.out.println("nextDouble: " + doubles.nextDouble());
        System.out.println("下一个: " + doubles.nextDouble());
        System.out.println("hasNext: " + doubles.hasNext());
        Double boxedDouble = new DoubleRange(3.5).next();
        System.out.println("next() 装箱: " + boxedDouble + "，类型 " + boxedDouble.getClass().getSimpleName());

        section("forEach-remaining");
        PrimitiveIterator.OfInt ints2 = new IntRange(1, 5);
        System.out.println("先取一个: " + ints2.nextInt());
        final StringBuilder r1 = new StringBuilder();
        ints2.forEachRemaining((int v) -> r1.append(v).append(' '));
        System.out.println("IntConsumer 剩余: " + r1.toString().trim());
        PrimitiveIterator<Integer, IntConsumer> base = new IntRange(6, 8);
        final StringBuilder r2 = new StringBuilder();
        base.forEachRemaining((IntConsumer) (v -> r2.append(v).append(' ')));
        System.out.println("T_CONS 剩余: " + r2.toString().trim());
        PrimitiveIterator.OfInt boxedAction = new IntRange(9, 11);
        final StringBuilder r3 = new StringBuilder();
        boxedAction.forEachRemaining((Integer v) -> r3.append(v).append(' '));
        System.out.println("Consumer 剩余: " + r3.toString().trim());
        PrimitiveIterator.OfLong longs2 = new LongRange(20L, 22L);
        final StringBuilder r4 = new StringBuilder();
        longs2.forEachRemaining((long v) -> r4.append(v).append(' '));
        System.out.println("LongConsumer 剩余: " + r4.toString().trim());
        PrimitiveIterator.OfDouble doubles2 = new DoubleRange(0.5, 1.5);
        final StringBuilder r5 = new StringBuilder();
        doubles2.forEachRemaining((double v) -> r5.append(v).append(' '));
        System.out.println("DoubleConsumer 剩余: " + r5.toString().trim());
        try {
            new IntRange(1, 2).forEachRemaining((IntConsumer) null);
        } catch (NullPointerException e) {
            System.out.println("action 为 null: " + e.getClass().getSimpleName());
        }
    }
}

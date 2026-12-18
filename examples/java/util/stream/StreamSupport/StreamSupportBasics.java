import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/**
 * StreamSupport：把 Spliterator 或其 Supplier 包装成 Stream / IntStream / LongStream / DoubleStream。
 */
public class StreamSupportBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("overview-custom-spliterator");
        Spliterator<String> custom = new Spliterator<String>() {
            private final String[] words = {"alpha", "beta", "gamma"};
            private int index = 0;

            @Override
            public boolean tryAdvance(Consumer<? super String> action) {
                if (index < words.length) {
                    action.accept(words[index++]);
                    return true;
                }
                return false;
            }

            @Override
            public Spliterator<String> trySplit() {
                return null;
            }

            @Override
            public long estimateSize() {
                return words.length - index;
            }

            @Override
            public int characteristics() {
                return Spliterator.ORDERED | Spliterator.SIZED;
            }
        };
        Stream<String> wrapped = StreamSupport.stream(custom, false);
        System.out.println("自定义 Spliterator 包装成流: " + wrapped.collect(Collectors.joining(" -> ")));
        System.out.println("IntStream 逐项乘 10 后求和: " + StreamSupport.intStream(Arrays.spliterator(new int[]{2, 3, 4}), false)
                .map(n -> n * 10)
                .sum());

        section("stream-spliterator-sequential");
        List<String> names = Arrays.asList("alice", "bob", "carol");
        Stream<String> sequence = StreamSupport.stream(names.spliterator(), false);
        System.out.println("顺序流: " + sequence.collect(Collectors.joining(", ")));
        System.out.println("isParallel: " + StreamSupport.stream(names.spliterator(), false).isParallel());

        section("stream-spliterator-parallel");
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        Stream<Integer> parallelStream = StreamSupport.stream(numbers.spliterator(), true);
        System.out.println("并行流 isParallel: " + parallelStream.isParallel());
        System.out.println("平方和: " + StreamSupport.stream(numbers.spliterator(), true)
                .mapToInt(n -> n * n)
                .sum());

        section("stream-supplier-lazy");
        List<String> source = new ArrayList<>(Arrays.asList("a", "bb", "ccc"));
        int[] calls = {0};
        Supplier<Spliterator<String>> supplier = () -> {
            calls[0]++;
            return source.spliterator();
        };
        int characteristics = source.spliterator().characteristics();
        Stream<String> lazy = StreamSupport.stream(supplier, characteristics, false);
        System.out.println("终端操作前 supplier 调用次数: " + calls[0]);
        System.out.println("元素: " + lazy.collect(Collectors.joining(",")) + "，调用次数: " + calls[0]);

        section("stream-supplier-reflects-changes");
        List<String> mutable = new ArrayList<>(Arrays.asList("x", "y"));
        Supplier<Spliterator<String>> lateSupplier = mutable::spliterator;
        Stream<String> late = StreamSupport.stream(lateSupplier, mutable.spliterator().characteristics(), false);
        mutable.add("z");
        System.out.println("创建流之后追加的元素也被包含: " + late.collect(Collectors.joining(",")));

        section("stream-null");
        try {
            StreamSupport.stream((Spliterator<String>) null, false);
        } catch (NullPointerException e) {
            System.out.println("spliterator 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            StreamSupport.stream((Supplier<Spliterator<String>>) null, 0, false);
        } catch (NullPointerException e) {
            System.out.println("supplier 为 null -> " + e.getClass().getSimpleName());
        }

        section("intStream-sequential");
        int[] ints = {3, 1, 4, 1, 5};
        Spliterator.OfInt intSpliterator = Arrays.spliterator(ints);
        IntStream intSequence = StreamSupport.intStream(intSpliterator, false);
        System.out.println("求和: " + intSequence.sum());
        System.out.println("isParallel: " + StreamSupport.intStream(Arrays.spliterator(ints), false).isParallel());

        section("intStream-parallel");
        int[] range = new int[10];
        for (int i = 0; i < range.length; i++) {
            range[i] = i + 1;
        }
        IntStream intParallel = StreamSupport.intStream(Arrays.spliterator(range), true);
        System.out.println("并行流 isParallel: " + intParallel.isParallel());
        System.out.println("平方和: " + StreamSupport.intStream(Arrays.spliterator(range), true)
                .map(n -> n * n)
                .sum());

        section("intStream-supplier");
        int[] data = {10, 20, 30};
        final int[] intCalls = {0};
        Supplier<Spliterator.OfInt> intSupplier = () -> {
            intCalls[0]++;
            return Arrays.spliterator(data);
        };
        int intChars = Arrays.spliterator(data).characteristics();
        IntStream lazyInts = StreamSupport.intStream(intSupplier, intChars, false);
        System.out.println("终端操作前 supplier 调用次数: " + intCalls[0]);
        System.out.println("最大值: " + lazyInts.max().getAsInt() + "，调用次数: " + intCalls[0]);

        section("intStream-null");
        try {
            StreamSupport.intStream((Spliterator.OfInt) null, false);
        } catch (NullPointerException e) {
            System.out.println("OfInt 为 null -> " + e.getClass().getSimpleName());
        }

        section("longStream-sequential");
        long[] longs = {100L, 200L, 300L};
        Spliterator.OfLong longSpliterator = Arrays.spliterator(longs);
        LongStream longSequence = StreamSupport.longStream(longSpliterator, false);
        System.out.println("求和: " + longSequence.sum());
        System.out.println("isParallel: " + StreamSupport.longStream(Arrays.spliterator(longs), false).isParallel());

        section("longStream-parallel");
        long[] big = {1000000000L, 2000000000L, 3000000000L};
        LongStream longParallel = StreamSupport.longStream(Arrays.spliterator(big), true);
        System.out.println("并行流 isParallel: " + longParallel.isParallel());
        System.out.println("求和: " + StreamSupport.longStream(Arrays.spliterator(big), true).sum());

        section("longStream-supplier");
        final int[] longCalls = {0};
        Supplier<Spliterator.OfLong> longSupplier = () -> {
            longCalls[0]++;
            return Arrays.spliterator(longs);
        };
        int longChars = Arrays.spliterator(longs).characteristics();
        LongStream lazyLongs = StreamSupport.longStream(longSupplier, longChars, false);
        System.out.println("终端操作前 supplier 调用次数: " + longCalls[0]);
        System.out.println("个数: " + lazyLongs.count() + "，调用次数: " + longCalls[0]);

        section("longStream-null");
        try {
            StreamSupport.longStream((Spliterator.OfLong) null, false);
        } catch (NullPointerException e) {
            System.out.println("OfLong 为 null -> " + e.getClass().getSimpleName());
        }

        section("doubleStream-sequential");
        double[] doubles = {1.5, 2.25, 3.25};
        Spliterator.OfDouble doubleSpliterator = Arrays.spliterator(doubles);
        DoubleStream doubleSequence = StreamSupport.doubleStream(doubleSpliterator, false);
        System.out.println("求和: " + doubleSequence.sum());
        System.out.println("isParallel: " + StreamSupport.doubleStream(Arrays.spliterator(doubles), false).isParallel());

        section("doubleStream-parallel");
        DoubleStream doubleParallel = StreamSupport.doubleStream(Arrays.spliterator(doubles), true);
        System.out.println("并行流 isParallel: " + doubleParallel.isParallel());
        System.out.println("最大值: " + StreamSupport.doubleStream(Arrays.spliterator(doubles), true).max().getAsDouble());

        section("doubleStream-supplier");
        final int[] doubleCalls = {0};
        Supplier<Spliterator.OfDouble> doubleSupplier = () -> {
            doubleCalls[0]++;
            return Arrays.spliterator(doubles);
        };
        int doubleChars = Arrays.spliterator(doubles).characteristics();
        DoubleStream lazyDoubles = StreamSupport.doubleStream(doubleSupplier, doubleChars, false);
        System.out.println("终端操作前 supplier 调用次数: " + doubleCalls[0]);
        System.out.println("平均值: " + lazyDoubles.average().getAsDouble() + "，调用次数: " + doubleCalls[0]);

        section("doubleStream-null");
        try {
            StreamSupport.doubleStream((Spliterator.OfDouble) null, false);
        } catch (NullPointerException e) {
            System.out.println("OfDouble 为 null -> " + e.getClass().getSimpleName());
        }
    }
}

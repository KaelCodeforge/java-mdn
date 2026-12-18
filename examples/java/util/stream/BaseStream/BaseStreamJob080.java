import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/** BaseStream 的 8 个成员：迭代/切分遍历、并行开关、关闭处理器与无序声明 */
public class BaseStreamJob080 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    enum Color { RED, BLUE, GREEN }

    static class Widget {
        final Color color;
        final int weight;

        Widget(Color color, int weight) {
            this.color = color;
            this.weight = weight;
        }

        Color getColor() {
            return color;
        }

        int getWeight() {
            return weight;
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        List<Widget> widgets = Arrays.asList(
                new Widget(Color.RED, 3),
                new Widget(Color.BLUE, 5),
                new Widget(Color.RED, 4));
        int sum = widgets.stream()
                .filter(w -> w.getColor() == Color.RED)
                .mapToInt(w -> w.getWeight())
                .sum();
        System.out.println("红色组件总重 = " + sum);

        section("close-basic");
        List<String> log = new ArrayList<String>();
        Stream<String> stream = Stream.of("a", "b").onClose(() -> log.add("closed-1"));
        System.out.println("close 前 log = " + log);
        stream.close();
        System.out.println("close 后 log = " + log);

        section("close-exception");
        Stream<String> failing = Stream.of("a")
                .onClose(() -> {
                    throw new IllegalArgumentException("handler-1");
                })
                .onClose(() -> {
                    throw new IllegalStateException("handler-2");
                });
        try {
            failing.close();
        } catch (RuntimeException e) {
            System.out.println("主异常 = " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.out.println("suppressed 个数 = " + e.getSuppressed().length);
            System.out.println("suppressed[0] = " + e.getSuppressed()[0]);
        }

        section("isParallel-basic");
        Stream<String> sequential = Stream.of("a", "b", "c");
        System.out.println("默认 = " + sequential.isParallel());
        System.out.println("parallel() 后 = " + sequential.parallel().isParallel());
        System.out.println("sequential() 后 = " + sequential.sequential().isParallel());
        System.out.println("parallelStream() = " + Arrays.asList(1, 2, 3).parallelStream().isParallel());

        section("iterator-basic");
        Iterator<String> it = Stream.of("a", "b", "c").iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        System.out.println("iterator 遍历结果 = " + sb);
        Stream<String> consumed = Stream.of("x", "y");
        consumed.iterator();
        try {
            consumed.iterator();
        } catch (IllegalStateException e) {
            System.out.println("再次取 iterator: " + e.getMessage());
        }

        section("onClose-order");
        List<String> order = new ArrayList<String>();
        Stream<String> piped = Stream.of("a")
                .onClose(() -> order.add("first"))
                .onClose(() -> order.add("second"));
        piped.close();
        System.out.println("处理器按注册顺序执行 = " + order);

        section("onClose-try-with-resources");
        List<String> auto = new ArrayList<String>();
        try (Stream<String> inBlock = Stream.of("a", "b").onClose(() -> auto.add("closed"))) {
            System.out.println("count = " + inBlock.count());
        }
        System.out.println("离开 try 块自动关闭 = " + auto);

        section("onClose-exception");
        List<String> allRan = new ArrayList<String>();
        Stream<String> boom = Stream.of("a")
                .onClose(() -> {
                    allRan.add("first-ran");
                    throw new IllegalArgumentException("first failed");
                })
                .onClose(() -> {
                    allRan.add("second-ran");
                    throw new IllegalStateException("second failed");
                });
        try {
            boom.close();
        } catch (RuntimeException e) {
            System.out.println("所有处理器都执行了 = " + allRan);
            System.out.println("抛给调用方的是第一个 = " + e.getClass().getSimpleName() + ": " + e.getMessage());
            System.out.println("其余作为 suppressed = " + e.getSuppressed()[0]);
        }

        section("parallel-basic");
        Stream<Integer> plain = Stream.of(1, 2, 3);
        System.out.println("parallel() 前 isParallel = " + plain.isParallel());
        Stream<Integer> par = plain.parallel();
        System.out.println("parallel() 后 isParallel = " + par.isParallel());
        System.out.println("求和 = " + par.mapToInt(Integer::intValue).sum());

        section("sequential-basic");
        Stream<Integer> par2 = Stream.of(1, 2, 3).parallel();
        System.out.println("parallel 流 isParallel = " + par2.isParallel());
        Stream<Integer> seq = par2.sequential();
        System.out.println("sequential() 后 isParallel = " + seq.isParallel());
        System.out.println("元素翻倍 = " + seq.map(x -> x * 2).collect(Collectors.toList()));

        section("spliterator-basic");
        Spliterator<String> sp = Stream.of("a", "b", "c").spliterator();
        System.out.println("estimateSize = " + sp.estimateSize());
        System.out.println("SIZED = " + sp.hasCharacteristics(Spliterator.SIZED));
        List<String> seen = new ArrayList<String>();
        sp.forEachRemaining(seen::add);
        System.out.println("forEachRemaining = " + seen);
        System.out.println("遍历后 estimateSize = " + sp.estimateSize());

        section("unordered-basic");
        TreeSet<Integer> distinct = Stream.of(3, 1, 2, 1, 3)
                .unordered()
                .distinct()
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println("unordered + distinct 的去重结果 = " + distinct);
        int total = IntStream.rangeClosed(1, 5)
                .boxed()
                .unordered()
                .parallel()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("parallel + unordered 求和 = " + total);
        System.out.println("unordered() 后 isParallel = " + Stream.of(1, 2).unordered().isParallel());
    }
}

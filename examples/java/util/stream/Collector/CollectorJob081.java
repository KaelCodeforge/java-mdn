import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Collector 的四个函数、of 工厂与 Characteristics 示例（job081） */
public class CollectorJob081 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static Collector<String, StringBuilder, String> makeJoiner(Collector.Characteristics... cs) {
        return Collector.of(
                StringBuilder::new,
                StringBuilder::append,
                (left, right) -> {
                    left.append(right);
                    return left;
                },
                StringBuilder::toString,
                cs);
    }

    public static void main(String[] args) {
        section("class-overview");
        System.out.println("Collectors.joining -> " + Stream.of("a", "b", "c").collect(Collectors.joining(", ")));
        Collector<String, StringBuilder, String> overviewJoiner = makeJoiner();
        System.out.println("自定义 Collector -> " + Arrays.asList("x", "y", "z").stream().collect(overviewJoiner));
        System.out.println("字符总数 -> " + Stream.of("ab", "cde", "f").collect(Collectors.summingInt(String::length)));

        section("supplier-basic");
        Collector<String, StringBuilder, String> supplierJoiner = makeJoiner();
        Supplier<StringBuilder> supplier = supplierJoiner.supplier();
        StringBuilder supplierContainer = supplier.get();
        System.out.println("新容器内容 -> [" + supplierContainer + "]");
        System.out.println("每次 get() 都是新容器 -> " + (supplier.get() != supplier.get()));
        List<String> collected = Stream.of("a", "b").collect(Collectors.toCollection(ArrayList::new));
        System.out.println("toCollection 的容器 -> " + collected.getClass().getSimpleName() + " " + collected);

        section("accumulator-basic");
        Collector<String, StringBuilder, String> accumulatorJoiner = makeJoiner();
        BiConsumer<StringBuilder, String> accumulator = accumulatorJoiner.accumulator();
        StringBuilder accumulatorContainer = new StringBuilder();
        accumulator.accept(accumulatorContainer, "he");
        accumulator.accept(accumulatorContainer, "llo");
        System.out.println("依次并入两个元素 -> " + accumulatorContainer);
        System.out.println("accumulator 修改的是同一个容器 -> " + (accumulatorContainer.toString().equals("hello")));

        section("combiner-basic");
        Collector<String, StringBuilder, String> combinerJoiner = makeJoiner();
        BinaryOperator<StringBuilder> combiner = combinerJoiner.combiner();
        StringBuilder leftContainer = new StringBuilder("abc");
        StringBuilder rightContainer = new StringBuilder("def");
        StringBuilder merged = combiner.apply(leftContainer, rightContainer);
        System.out.println("合并结果 -> " + merged);
        System.out.println("返回的就是左容器 -> " + (merged == leftContainer));
        System.out.println("并行流也走 combiner -> "
                + Stream.of("a", "b", "c", "d").parallel().collect(combinerJoiner));

        section("finisher-basic");
        Collector<String, StringBuilder, String> finisherJoiner = makeJoiner();
        Function<StringBuilder, String> finisher = finisherJoiner.finisher();
        System.out.println("finisher 把容器转成最终结果 -> [" + finisher.apply(new StringBuilder("done")) + "]");
        System.out.println("结果类型 -> " + finisher.apply(new StringBuilder("done")).getClass().getSimpleName());
        Collector<String, StringBuilder, StringBuilder> identity = Collector.of(
                StringBuilder::new, StringBuilder::append,
                (left, right) -> {
                    left.append(right);
                    return left;
                });
        StringBuilder identityBuf = new StringBuilder("same");
        System.out.println("IDENTITY_FINISH 的 finisher 原样返回容器 -> " + (identity.finisher().apply(identityBuf) == identityBuf));

        section("characteristics-basic");
        Collector<String, StringBuilder, String> withCs = makeJoiner(Collector.Characteristics.UNORDERED);
        Set<Collector.Characteristics> cs = withCs.characteristics();
        System.out.println("characteristics() -> " + cs);
        System.out.println("包含 UNORDERED -> " + cs.contains(Collector.Characteristics.UNORDERED));
        System.out.println("包含 IDENTITY_FINISH -> " + cs.contains(Collector.Characteristics.IDENTITY_FINISH));
        Collector<String, StringBuilder, String> none = makeJoiner();
        System.out.println("不传特性 -> " + none.characteristics());
        System.out.println("Collectors.joining 的特性 -> " + Collectors.joining().characteristics());
        Set<Collector.Characteristics> immutable = Collector.of(
                StringBuilder::new, StringBuilder::append,
                (left, right) -> left, Collector.Characteristics.CONCURRENT).characteristics();
        try {
            immutable.add(Collector.Characteristics.UNORDERED);
        } catch (UnsupportedOperationException ex) {
            System.out.println("特性集合不可修改 -> " + ex.getClass().getSimpleName());
        }

        section("of-basic");
        Collector<String, ?, TreeSet<String>> intoTreeSet = Collector.of(
                (Supplier<TreeSet<String>>) TreeSet::new,
                TreeSet::add,
                (left, right) -> {
                    left.addAll(right);
                    return left;
                },
                Collector.Characteristics.UNORDERED);
        System.out.println("四参 of 收进 TreeSet -> " + Stream.of("c", "a", "b").collect(intoTreeSet));
        System.out.println("四参 of 自动带 IDENTITY_FINISH -> "
                + intoTreeSet.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
        System.out.println("四参 of 再带 UNORDERED -> " + intoTreeSet.characteristics());
        Collector<String, List<String>, List<String>> sorted = Collector.of(
                ArrayList::new,
                List::add,
                (left, right) -> {
                    left.addAll(right);
                    return left;
                },
                (Function<List<String>, List<String>>) sortedList -> {
                    Collections.sort(sortedList);
                    return sortedList;
                },
                Collector.Characteristics.UNORDERED);
        System.out.println("五参 of 带 finisher 排序 -> " + Stream.of("c", "a", "b").collect(sorted));
        System.out.println("五参 of 的特性 -> " + sorted.characteristics());
        try {
            Collector.<String, StringBuilder, String>of(StringBuilder::new, null,
                    (left, right) -> left, (StringBuilder sb) -> sb.toString());
        } catch (NullPointerException ex) {
            System.out.println("任一参数为 null -> " + ex.getClass().getName());
        }
        try {
            Collector.<String, StringBuilder>of((Supplier<StringBuilder>) null,
                    (acc, item) -> acc.append(item), (left, right) -> left, Collector.Characteristics.UNORDERED);
        } catch (NullPointerException ex) {
            System.out.println("supplier 为 null -> " + ex.getClass().getName());
        }

        section("Characteristics-values");
        System.out.println("values() -> " + Arrays.toString(Collector.Characteristics.values()));
        System.out.println("valueOf(\"UNORDERED\") -> " + Collector.Characteristics.valueOf("UNORDERED"));
        System.out.println("CONCURRENT 序号 -> " + Collector.Characteristics.CONCURRENT.ordinal());
        System.out.println("IDENTITY_FINISH 名称 -> " + Collector.Characteristics.IDENTITY_FINISH.name());
        Collector<String, StringBuilder, StringBuilder> defaultCollector = Collector.of(
                StringBuilder::new, StringBuilder::append,
                (left, right) -> {
                    left.append(right);
                    return left;
                });
        System.out.println("四参 of 默认特性 -> " + defaultCollector.characteristics());
        System.out.println("是否含 IDENTITY_FINISH -> "
                + defaultCollector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
    }
}

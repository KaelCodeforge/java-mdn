import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;

/** BinaryOperator：同类型二元运算，以及 minBy / maxBy 工厂方法 */
public class BinaryOperatorJob096 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-basics");
        BinaryOperator<Integer> add = (left, right) -> left + right;
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        Optional<Integer> total = numbers.stream().reduce(add);
        System.out.println("add.apply(2, 3): " + add.apply(2, 3));
        System.out.println("reduce 求和: " + total.get());
        BinaryOperator<String> longer = (left, right) -> left.length() >= right.length() ? left : right;
        System.out.println("longer.apply(\"cat\", \"elephant\"): " + longer.apply("cat", "elephant"));

        section("maxBy-basic");
        List<Integer> maxNumbers = Arrays.asList(1, 2, 3, 4);
        BinaryOperator<Integer> maxNatural = BinaryOperator.maxBy(Comparator.<Integer>naturalOrder());
        System.out.println("maxBy(naturalOrder).apply(3, 7): " + maxNatural.apply(3, 7));
        System.out.println("maxBy(naturalOrder).apply(7, 3): " + maxNatural.apply(7, 3));
        System.out.println("maxBy(naturalOrder).apply(5, 5): " + maxNatural.apply(5, 5));
        System.out.println("reduce 取最大值: " + maxNumbers.stream().reduce(maxNatural).get());
        BinaryOperator<String> maxByLength = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
        System.out.println("按长度取较长: " + maxByLength.apply("cat", "elephant"));
        System.out.println("按长度取较长: " + maxByLength.apply("elephant", "cat"));

        section("maxBy-tie");
        BinaryOperator<String> maxByLengthTie = BinaryOperator.maxBy(Comparator.comparingInt(String::length));
        System.out.println("长度相同返回第一个操作数: " + maxByLengthTie.apply("bb", "aa"));
        System.out.println("换一下顺序: " + maxByLengthTie.apply("aa", "bb"));

        section("maxBy-null");
        try {
            BinaryOperator.maxBy(null);
        } catch (NullPointerException e) {
            System.out.println("maxBy(null) 抛出: " + e.getClass().getSimpleName());
        }
        BinaryOperator<String> nullSafe = BinaryOperator.maxBy(Comparator.nullsFirst(Comparator.<String>naturalOrder()));
        System.out.println("comparator 自己容忍 null: " + nullSafe.apply(null, "a"));

        section("minBy-basic");
        List<Integer> minNumbers = Arrays.asList(1, 2, 3, 4);
        BinaryOperator<Integer> minNatural = BinaryOperator.minBy(Comparator.<Integer>naturalOrder());
        System.out.println("minBy(naturalOrder).apply(3, 7): " + minNatural.apply(3, 7));
        System.out.println("minBy(naturalOrder).apply(7, 3): " + minNatural.apply(7, 3));
        System.out.println("minBy(naturalOrder).apply(5, 5): " + minNatural.apply(5, 5));
        System.out.println("reduce 取最小值: " + minNumbers.stream().reduce(minNatural).get());
        BinaryOperator<String> minByLength = BinaryOperator.minBy(Comparator.comparingInt(String::length));
        System.out.println("按长度取较短: " + minByLength.apply("cat", "elephant"));
        System.out.println("按长度取较短: " + minByLength.apply("elephant", "cat"));
        List<String> words = Arrays.asList("pear", "fig", "banana", "kiwi");
        System.out.println("reduce 取最短单词: " + words.stream().reduce(minByLength).get());

        section("minBy-tie");
        BinaryOperator<String> minByLengthTie = BinaryOperator.minBy(Comparator.comparingInt(String::length));
        System.out.println("长度相同返回第一个操作数: " + minByLengthTie.apply("bb", "aa"));
        System.out.println("换一下顺序: " + minByLengthTie.apply("aa", "bb"));

        section("minBy-null");
        try {
            BinaryOperator.minBy(null);
        } catch (NullPointerException e) {
            System.out.println("minBy(null) 抛出: " + e.getClass().getSimpleName());
        }
        BinaryOperator<String> nullSafeMin = BinaryOperator.minBy(Comparator.nullsLast(Comparator.<String>naturalOrder()));
        System.out.println("comparator 自己容忍 null: " + nullSafeMin.apply("a", null));
    }
}

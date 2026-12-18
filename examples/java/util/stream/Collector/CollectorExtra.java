import java.util.List;
import java.util.Set;
import java.util.StringJoiner;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/** Collector.characteristics()：查看收集器声明的特性集合 */
public class CollectorExtra {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("characteristics-basic");
        Collector<String, ?, List<String>> toListCollector = Collectors.toList();
        Set<Collector.Characteristics> toListChars = toListCollector.characteristics();
        System.out.println("toList 含 IDENTITY_FINISH -> " + toListChars.contains(Collector.Characteristics.IDENTITY_FINISH));
        System.out.println("toList 含 UNORDERED -> " + toListChars.contains(Collector.Characteristics.UNORDERED));
        System.out.println("toList 含 CONCURRENT -> " + toListChars.contains(Collector.Characteristics.CONCURRENT));
        System.out.println("toList 特性个数 -> " + toListChars.size());
        Collector<String, ?, Set<String>> toSetCollector = Collectors.toSet();
        System.out.println("toSet 含 UNORDERED -> " + toSetCollector.characteristics().contains(Collector.Characteristics.UNORDERED));
        System.out.println("toSet 含 IDENTITY_FINISH -> " + toSetCollector.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));

        section("characteristics-custom");
        Collector<String, StringBuilder, String> custom = Collector.of(
                StringBuilder::new,
                StringBuilder::append,
                StringBuilder::append,
                StringBuilder::toString,
                Collector.Characteristics.UNORDERED,
                Collector.Characteristics.IDENTITY_FINISH);
        System.out.println("自定义含 UNORDERED -> " + custom.characteristics().contains(Collector.Characteristics.UNORDERED));
        System.out.println("自定义含 IDENTITY_FINISH -> " + custom.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
        System.out.println("自定义特性个数 -> " + custom.characteristics().size());

        section("characteristics-join");
        Collector<CharSequence, ?, String> joining = Collectors.joining(",", "[", "]");
        System.out.println("joining 含 IDENTITY_FINISH -> " + joining.characteristics().contains(Collector.Characteristics.IDENTITY_FINISH));
        System.out.println("joining 特性为空 -> " + joining.characteristics().isEmpty());

        section("characteristics-unmodifiable");
        try {
            toListChars.add(Collector.Characteristics.CONCURRENT);
        } catch (UnsupportedOperationException e) {
            System.out.println("characteristics() 不可修改 -> " + e.getClass().getSimpleName());
        }
        System.out.println("toList 仍不含 CONCURRENT -> " + !toListChars.contains(Collector.Characteristics.CONCURRENT));
    }
}

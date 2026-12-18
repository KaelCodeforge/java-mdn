import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Stream.builder()：创建可逐个添加元素的流构建器 */
public class StreamBuilderExtra {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("builder-basic");
        Stream<String> built = Stream.<String>builder().add("a").add("b").add("c").build();
        System.out.println("build 后的元素 -> " + built.collect(Collectors.toList()));
        Stream.Builder<String> builder = Stream.builder();
        builder.accept("x");
        builder.add("y");
        System.out.println("accept/add 混用 -> " + builder.build().collect(Collectors.toList()));

        section("builder-empty");
        System.out.println("空构建器的元素个数 -> " + Stream.<String>builder().build().count());

        section("builder-chain");
        Stream.Builder<Integer> chained = Stream.builder();
        System.out.println("add 返回自身 -> " + (chained.add(1) == chained));
        System.out.println("链式添加后 build -> " + chained.add(2).add(3).build().collect(Collectors.toList()));

        section("builder-independent");
        Stream.Builder<String> first = Stream.builder();
        Stream.Builder<String> second = Stream.builder();
        first.add("one");
        second.add("two");
        System.out.println("first -> " + first.build().collect(Collectors.toList()));
        System.out.println("second -> " + second.build().collect(Collectors.toList()));
        System.out.println("两次 builder() 得到不同实例 -> " + (first != second));

        section("builder-after-build");
        Stream.Builder<String> once = Stream.builder();
        once.add("only");
        List<String> result = once.build().collect(Collectors.toList());
        try {
            once.add("more");
        } catch (IllegalStateException e) {
            System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
        }
        System.out.println("已构建的流不受影响 -> " + result);
    }
}

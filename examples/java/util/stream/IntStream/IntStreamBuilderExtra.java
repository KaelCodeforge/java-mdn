import java.util.Arrays;
import java.util.stream.IntStream;

/** IntStream.builder()：创建原始类型流构建器 */
public class IntStreamBuilderExtra {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("builder-basic");
        IntStream.Builder builder = IntStream.builder();
        builder.add(1);
        builder.accept(2);
        builder.add(3);
        IntStream built = builder.build();
        System.out.println("build 后转数组 -> " + Arrays.toString(built.toArray()));

        section("builder-chain");
        IntStream.Builder chained = IntStream.builder();
        System.out.println("add 返回自身 -> " + (chained.add(1) == chained));
        IntStream chainedStream = chained.add(2).add(3).build();
        System.out.println("链式添加后求和 -> " + chainedStream.sum());

        section("builder-empty");
        IntStream emptyBuilt = IntStream.builder().build();
        System.out.println("空构建器的元素个数 -> " + emptyBuilt.count());

        section("builder-after-build");
        IntStream.Builder once = IntStream.builder();
        once.add(1);
        IntStream onceStream = once.build();
        try {
            once.add(2);
        } catch (IllegalStateException e) {
            System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
        }
        System.out.println("已构建的流不受影响 -> " + onceStream.count());
    }
}

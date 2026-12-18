import java.util.Arrays;
import java.util.stream.LongStream;

/** LongStream.builder()：创建原始类型流构建器 */
public class LongStreamBuilderExtra {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("builder-basic");
        LongStream.Builder builder = LongStream.builder();
        builder.add(1L);
        builder.accept(2L);
        builder.add(3L);
        LongStream built = builder.build();
        System.out.println("build 后转数组 -> " + Arrays.toString(built.toArray()));

        section("builder-chain");
        LongStream.Builder chained = LongStream.builder();
        System.out.println("add 返回自身 -> " + (chained.add(1L) == chained));
        LongStream chainedStream = chained.add(2L).add(3L).build();
        System.out.println("链式添加后求和 -> " + chainedStream.sum());

        section("builder-empty");
        LongStream emptyBuilt = LongStream.builder().build();
        System.out.println("空构建器的元素个数 -> " + emptyBuilt.count());

        section("builder-after-build");
        LongStream.Builder once = LongStream.builder();
        once.add(1L);
        LongStream onceStream = once.build();
        try {
            once.add(2L);
        } catch (IllegalStateException e) {
            System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
        }
        System.out.println("已构建的流不受影响 -> " + onceStream.count());
    }
}

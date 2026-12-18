import java.util.Arrays;
import java.util.stream.DoubleStream;

/** DoubleStream.builder()：创建原始类型流构建器 */
public class DoubleStreamBuilderExtra {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("builder-basic");
        DoubleStream.Builder builder = DoubleStream.builder();
        builder.add(1.5);
        builder.accept(2.5);
        builder.add(3.5);
        DoubleStream built = builder.build();
        System.out.println("build 后转数组 -> " + Arrays.toString(built.toArray()));

        section("builder-chain");
        DoubleStream.Builder chained = DoubleStream.builder();
        System.out.println("add 返回自身 -> " + (chained.add(1.5) == chained));
        DoubleStream chainedStream = chained.add(2.5).add(3.5).build();
        System.out.println("链式添加后求和 -> " + chainedStream.sum());

        section("builder-empty");
        DoubleStream emptyBuilt = DoubleStream.builder().build();
        System.out.println("空构建器的元素个数 -> " + emptyBuilt.count());

        section("builder-after-build");
        DoubleStream.Builder once = DoubleStream.builder();
        once.add(1.5);
        DoubleStream onceStream = once.build();
        try {
            once.add(2.5);
        } catch (IllegalStateException e) {
            System.out.println("build 后再 add -> " + e.getClass().getSimpleName());
        }
        System.out.println("已构建的流不受影响 -> " + onceStream.count());
    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;
import java.util.stream.Collectors;

/** asList / stream / spliterator / setAll / parallelSetAll / parallelPrefix 的示例 */
public class Functional {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("as-list");
        List<String> names = Arrays.asList("a", "b", "c");
        System.out.println("内容: " + names);
        System.out.println("长度固定吗: " + names.size());

        section("as-list-fixed");
        String[] backing = {"a", "b", "c"};
        List<String> fixed = Arrays.asList(backing);
        try {
            fixed.add("d");
        } catch (UnsupportedOperationException e) {
            System.out.println("add -> UnsupportedOperationException（固定长度）");
        }
        fixed.set(0, "z");
        System.out.println("set 可以改: " + fixed);
        System.out.println("写回了背后的原数组: " + Arrays.toString(backing));

        section("as-list-line");
        int[] nums = {1, 2, 3};
        System.out.println("基本类型数组包出来只有 1 个元素: " + Arrays.asList(nums).size());
        System.out.println("用装箱后的才逐个入列: " + Arrays.asList(1, 2, 3));

        section("as-list-mutable-copy");
        List<String> copy = new ArrayList<>(Arrays.asList("a", "b"));
        copy.add("c");
        System.out.println("包一层 ArrayList 才能加: " + copy);

        section("stream-array");
        int[] arr = {1, 2, 3, 4};
        System.out.println("求和: " + Arrays.stream(arr).sum());
        System.out.println("转字符串: " + Arrays.stream(arr).mapToObj(String::valueOf)
                .collect(Collectors.joining("-")));

        section("stream-range");
        System.out.println("[1, 3): " + Arrays.stream(arr, 1, 3).mapToObj(String::valueOf)
                .collect(Collectors.joining(",")));

        section("spliterator");
        Spliterator.OfInt sp = Arrays.spliterator(arr);
        System.out.println("有序: " + sp.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("有大小: " + sp.hasCharacteristics(Spliterator.SIZED));
        Spliterator.OfInt rest = sp.trySplit();
        System.out.println("切一刀后，前半还有元素: " + (rest != null && rest.estimateSize() > 0));

        section("set-all");
        int[] squares = new int[5];
        Arrays.setAll(squares, i -> i * i);
        System.out.println("下标平方: " + Arrays.toString(squares));

        section("parallel-set-all");
        int[] parallel = new int[5];
        Arrays.parallelSetAll(parallel, i -> i * i);
        System.out.println("并行生成结果一样: " + Arrays.toString(parallel));

        section("parallel-prefix");
        int[] prefix = {1, 2, 3, 4};
        Arrays.parallelPrefix(prefix, (left, right) -> left + right);
        System.out.println("前缀和: " + Arrays.toString(prefix));

        section("parallel-prefix-range");
        int[] part = {1, 2, 3, 4, 5};
        Arrays.parallelPrefix(part, 1, 4, (left, right) -> left * right);
        System.out.println("只算 [1, 4): " + Arrays.toString(part));
    }
}

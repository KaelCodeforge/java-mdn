import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** SafeVarargs：向编译器声明可变参数方法体不会做不安全的操作 */
public class SafeVarargsJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SafeVarargs
    static <T> List<T> listOf(T... items) {
        return new ArrayList<T>(Arrays.asList(items));
    }

    static class Joiner {
        @SafeVarargs
        final String join(String... parts) {
            StringBuilder builder = new StringBuilder();
            for (String part : parts) {
                builder.append(part);
            }
            return builder.toString();
        }
    }

    @SafeVarargs
    static void unsafe(List<String>... stringLists) {
        Object[] array = stringLists;
        List<Integer> tmpList = Arrays.asList(42);
        array[0] = tmpList;
        String s = stringLists[0].get(0);
        System.out.println("读取到: " + s);
    }

    public static void main(String[] args) throws Exception {
        section("safe-varargs-factory");
        List<String> list = listOf("a", "b", "c");
        System.out.println("listOf -> " + list);
        System.out.println("元素类型 -> " + list.get(0).getClass().getName());
        List<Integer> empty = listOf();
        System.out.println("listOf() -> " + empty);

        section("safe-final-method");
        Joiner joiner = new Joiner();
        System.out.println("join -> " + joiner.join("x", "y", "z"));

        section("meta-annotations");
        Retention retention = SafeVarargs.class.getAnnotation(Retention.class);
        Target target = SafeVarargs.class.getAnnotation(Target.class);
        System.out.println("Retention -> " + retention.value());
        System.out.println("Target -> " + Arrays.toString(target.value()));
        Method method = SafeVarargsJob113.class.getDeclaredMethod("listOf", Object[].class);
        System.out.println("运行期读到 @SafeVarargs -> " + method.isAnnotationPresent(SafeVarargs.class));

        section("unsafe-body");
        try {
            unsafe(new ArrayList<String>(), new ArrayList<String>());
        } catch (ClassCastException e) {
            System.out.println("运行时捕获 -> " + e.getClass().getSimpleName());
        }
    }
}

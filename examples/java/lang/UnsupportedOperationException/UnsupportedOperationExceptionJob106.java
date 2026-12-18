import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * UnsupportedOperationException 类页示例。
 */
public class UnsupportedOperationExceptionJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("unmodifiable-list-add");
        List<String> readOnly = Collections.unmodifiableList(Arrays.asList("a", "b"));
        try {
            readOnly.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变列表 add -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("unmodifiable-list-set");
        List<String> readOnlyForSet = Collections.unmodifiableList(Arrays.asList("a", "b"));
        try {
            readOnlyForSet.set(0, "z");
        } catch (UnsupportedOperationException e) {
            System.out.println("不可变列表 set -> " + e.getClass().getSimpleName());
        }

        section("empty-list-add");
        try {
            Collections.emptyList().add("x");
        } catch (UnsupportedOperationException e) {
            System.out.println("emptyList().add -> " + e.getClass().getSimpleName());
        }

        section("fixed-size-list");
        List<String> fixed = Arrays.asList("a", "b");
        System.out.println("set 允许并返回旧值 -> " + fixed.set(0, "z"));
        System.out.println("修改后的列表 -> " + fixed);
        try {
            fixed.remove(0);
        } catch (UnsupportedOperationException e) {
            System.out.println("定长列表 remove -> " + e.getClass().getSimpleName());
        }

        section("throw-and-catch");
        try {
            throw new UnsupportedOperationException("当前实现不支持该操作");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}

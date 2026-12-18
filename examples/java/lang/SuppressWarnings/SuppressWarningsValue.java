import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;

/**
 * SuppressWarnings.value() 的示例。
 */
public class SuppressWarningsValue {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings({"unchecked", "deprecation"})
    static List<String> uncheckedValues() {
        List raw = new ArrayList();
        raw.add("one");
        raw.add("two");
        return (List<String>) raw;
    }

    public static void main(String[] args) throws Exception {
        section("value-usage");
        System.out.println("注解类型 -> " + SuppressWarnings.class.getName());
        List<String> names = uncheckedValues();
        System.out.println("被注解方法返回值 -> " + names);

        section("value-declaration");
        Method valueMethod = SuppressWarnings.class.getDeclaredMethod("value");
        System.out.println("value() 返回类型是数组 -> " + valueMethod.getReturnType().isArray());
        System.out.println("value() 元素类型 -> "
                + valueMethod.getReturnType().getComponentType().getName());
        System.out.println("value() 是抽象方法 -> " + Modifier.isAbstract(valueMethod.getModifiers()));

        section("value-source-retention");
        Method annotated = SuppressWarningsValue.class.getDeclaredMethod("uncheckedValues");
        System.out.println("运行时读到 SuppressWarnings -> "
                + annotated.getAnnotation(SuppressWarnings.class));
        System.out.println("SuppressWarnings 本身是注解类型 -> "
                + SuppressWarnings.class.isAnnotation());
    }
}

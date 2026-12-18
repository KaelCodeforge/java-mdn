import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * SuppressWarnings 的基本用法示例。
 */
public class SuppressWarningsBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @SuppressWarnings("unchecked")
    static List<String> rawList() {
        List raw = new ArrayList();
        raw.add("alpha");
        raw.add("beta");
        return (List<String>) raw;
    }

    @SuppressWarnings({"unchecked", "unchecked"})
    static String duplicateNames() {
        return "重复名称被忽略";
    }

    @SuppressWarnings("future-warning")
    static String unknownName() {
        return "未识别的名称被忽略";
    }

    public static void main(String[] args) throws Exception {
        section("suppress-on-method");
        List<String> names = rawList();
        System.out.println("返回值 -> " + names);
        System.out.println("元素类型 -> " + names.get(0).getClass().getName());

        section("source-retention");
        Retention retention = SuppressWarnings.class.getAnnotation(Retention.class);
        System.out.println("Retention -> " + retention.value());
        Method method = SuppressWarningsBasics.class.getDeclaredMethod("rawList");
        System.out.println("运行时读到注解 -> " + method.getAnnotation(SuppressWarnings.class));

        section("targets");
        Target target = SuppressWarnings.class.getAnnotation(Target.class);
        System.out.println("可用元素 -> " + Arrays.toString(target.value()));

        section("duplicate-names");
        System.out.println("重复告警名 -> " + duplicateNames());
        System.out.println("未识别的告警名 -> " + unknownName());
    }
}

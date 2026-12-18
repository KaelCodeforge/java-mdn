// @require-jdk 17
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.reflect.Method;

/** Deprecated：标记程序元素已弃用，编译器在使用处给出警告 */
public class DeprecatedJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @Deprecated
    static class Legacy {
        int value() {
            return 1;
        }
    }

    @Deprecated(since = "1.8", forRemoval = true)
    static String oldApi() {
        return "旧接口";
    }

    static String newApi() {
        return "新接口";
    }

    @SuppressWarnings("deprecation")
    public static void main(String[] args) throws Exception {
        section("annotation-usage");
        System.out.println("Legacy 上有 @Deprecated: " + Legacy.class.isAnnotationPresent(Deprecated.class));
        System.out.println("newApi(): " + newApi());

        section("annotation-elements");
        Method oldMethod = DeprecatedJob113.class.getDeclaredMethod("oldApi");
        Deprecated annotation = oldMethod.getAnnotation(Deprecated.class);
        System.out.println("since -> " + annotation.since());
        System.out.println("forRemoval -> " + annotation.forRemoval());
        Method newMethod = DeprecatedJob113.class.getDeclaredMethod("newApi");
        System.out.println("newApi 上有 @Deprecated: " + (newMethod.getAnnotation(Deprecated.class) != null));

        section("meta-annotations");
        Retention retention = Deprecated.class.getAnnotation(Retention.class);
        System.out.println("Retention -> " + retention.value());
        System.out.println("Documented -> " + Deprecated.class.isAnnotationPresent(Documented.class));
    }
}

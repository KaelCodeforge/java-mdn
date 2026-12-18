import java.lang.reflect.Method;

/**
 * NoSuchMethodException 类页示例：反射查找方法失败时抛出。
 */
public class NoSuchMethodExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("reflection-get-method");
        Method length = String.class.getMethod("length");
        System.out.println("找到方法 -> " + length.getName());
        System.out.println("返回类型 -> " + length.getReturnType().getSimpleName());

        section("reflection-with-parameter-types");
        Method parseInt = Integer.class.getMethod("parseInt", String.class);
        System.out.println("找到方法 -> " + parseInt.getName());
        System.out.println("参数个数 -> " + parseInt.getParameterTypes().length);
        System.out.println("参数类型 -> " + parseInt.getParameterTypes()[0].getSimpleName());

        section("missing-method");
        try {
            String.class.getMethod("missing");
        } catch (NoSuchMethodException e) {
            System.out.println("getMethod 找不到 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("wrong-parameter-types");
        try {
            String.class.getMethod("substring", Integer.class);
        } catch (NoSuchMethodException e) {
            System.out.println("参数类型不匹配 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("catch-as-reflective-operation-exception");
        try {
            String.class.getDeclaredMethod("noSuchMethod");
        } catch (ReflectiveOperationException e) {
            System.out.println("按 ReflectiveOperationException 捕获 -> " + e.getClass().getName());
            System.out.println("是受检异常 -> " + (e instanceof Exception));
        }
    }
}

/**
 * NullPointerException 类页示例：常见触发场景与显式抛出。
 */
public class NullPointerExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Point {
        int x;
    }

    public static void main(String[] args) {
        section("call-method-on-null");
        String text = null;
        try {
            text.length();
        } catch (NullPointerException e) {
            System.out.println("调用 null 的实例方法 -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("access-field-on-null");
        Point point = null;
        try {
            int x = point.x;
            System.out.println(x);
        } catch (NullPointerException e) {
            System.out.println("访问 null 对象的字段 -> " + e.getClass().getSimpleName());
        }

        section("array-length-on-null");
        int[] numbers = null;
        try {
            int size = numbers.length;
            System.out.println(size);
        } catch (NullPointerException e) {
            System.out.println("取 null 数组的长度 -> " + e.getClass().getSimpleName());
        }

        section("array-slot-on-null");
        try {
            numbers[0] = 1;
        } catch (NullPointerException e) {
            System.out.println("读写 null 数组的元素 -> " + e.getClass().getSimpleName());
        }

        section("throw-null");
        try {
            throw null;
        } catch (NullPointerException e) {
            System.out.println("throw null -> " + e.getClass().getName());
        }

        section("unboxing-null");
        Integer boxed = null;
        try {
            int value = boxed;
            System.out.println(value);
        } catch (NullPointerException e) {
            System.out.println("自动拆箱 null -> " + e.getClass().getSimpleName());
        }

        section("explicit-throw");
        try {
            throw new NullPointerException("参数 name 不能为空");
        } catch (RuntimeException e) {
            System.out.println("显式抛出并捕获 -> " + e.getClass().getName() + ": " + e.getMessage());
        }
    }
}

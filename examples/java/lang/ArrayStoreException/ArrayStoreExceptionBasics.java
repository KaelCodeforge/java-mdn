/**
 * ArrayStoreException 类页示例。
 */
public class ArrayStoreExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("array-store-mismatch");
        Object[] objects = new String[3];
        objects[0] = "合法";
        System.out.println("存放 String -> " + objects[0]);
        try {
            objects[1] = Integer.valueOf(42);
        } catch (ArrayStoreException e) {
            System.out.println("向 String[] 存放 Integer -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
        }

        section("compatible-store");
        Object[] again = new String[2];
        again[0] = "hello";
        System.out.println("运行时类型检查通过 -> " + again[0]);

        section("primitive-array-safe");
        int[] ints = new int[2];
        ints[0] = 1;
        System.out.println("基本类型数组 -> " + ints[0]);

        section("throw-and-catch");
        try {
            throw new ArrayStoreException("数组元素类型不兼容");
        } catch (RuntimeException e) {
            System.out.println("按 RuntimeException 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}

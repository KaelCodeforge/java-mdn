/**
 * NegativeArraySizeException 类页与构造器页示例。
 */
public class NegativeArraySizeExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("negative-size-array");
        int size = -1;
        try {
            int[] array = new int[size];
            array[0] = 0;
        } catch (NegativeArraySizeException e) {
            System.out.println("new int[-1] -> " + e.getClass().getName());
            System.out.println("是 RuntimeException -> " + (e instanceof RuntimeException));
            System.out.println("getMessage() -> " + e.getMessage());
        }

        section("multidimensional");
        try {
            byte[][] table = new byte[2][-3];
            table[0][0] = 0;
        } catch (NegativeArraySizeException e) {
            System.out.println("new byte[2][-3] -> " + e.getClass().getSimpleName());
        }

        section("zero-size-allowed");
        int[] empty = new int[0];
        System.out.println("new int[0] 合法 -> length = " + empty.length);

        section("throw-and-catch");
        try {
            throw new NegativeArraySizeException("数组长度不能为负数");
        } catch (RuntimeException e) {
            System.out.println("手工抛出 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("constructors-no-arg");
        NegativeArraySizeException noArg = new NegativeArraySizeException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        NegativeArraySizeException withMessage = new NegativeArraySizeException("长度 -5 不合法");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("getCause()   -> " + withMessage.getCause());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        NegativeArraySizeException nullMessage = new NegativeArraySizeException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("等同于不带消息 -> " + (nullMessage.getMessage() == null));
    }
}

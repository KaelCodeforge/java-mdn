/**
 * IndexOutOfBoundsException：各类下标越界的统一父类示例。
 */
public class IndexOutOfBoundsExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class InvalidSlotException extends IndexOutOfBoundsException {
        InvalidSlotException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        section("array-index");
        int[] numbers = {10, 20, 30};
        int value = -1;
        try {
            value = numbers[3];
        } catch (IndexOutOfBoundsException e) {
            System.out.println("数组越界 -> " + e.getClass().getName());
            System.out.println("是 ArrayIndexOutOfBoundsException -> " + (e instanceof ArrayIndexOutOfBoundsException));
        }

        section("string-index");
        try {
            "abc".charAt(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("字符串越界 -> " + e.getClass().getName());
            System.out.println("是 StringIndexOutOfBoundsException -> " + (e instanceof StringIndexOutOfBoundsException));
        }

        section("custom-subclass");
        try {
            throw new InvalidSlotException("槽位下标必须在 0 到 3 之间");
        } catch (IndexOutOfBoundsException e) {
            System.out.println("自定义子类 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}

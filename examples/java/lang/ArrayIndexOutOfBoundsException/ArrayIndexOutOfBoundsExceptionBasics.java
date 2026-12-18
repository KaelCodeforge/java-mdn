/**
 * ArrayIndexOutOfBoundsException 类页示例。
 */
public class ArrayIndexOutOfBoundsExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        section("negative-index");
        try {
            int value = numbers[-1];
            numbers[0] = value;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("numbers[-1] -> " + e.getClass().getName());
            System.out.println("是 IndexOutOfBoundsException -> " + (e instanceof IndexOutOfBoundsException));
        }

        section("index-equals-length");
        try {
            int value = numbers[numbers.length];
            numbers[0] = value;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("numbers[length] -> " + e.getClass().getSimpleName());
        }

        section("index-beyond-length");
        try {
            int value = numbers[10];
            numbers[0] = value;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("numbers[10] -> " + e.getClass().getSimpleName());
        }

        section("caught-as-index-out-of-bounds");
        try {
            throw new ArrayIndexOutOfBoundsException(7);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("捕获类型 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
        }
    }
}

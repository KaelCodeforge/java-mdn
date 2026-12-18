import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * InputMismatchException 示例：构造器与 Scanner 读取不匹配的输入。
 */
public class InputMismatchExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        InputMismatchException noArg = new InputMismatchException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        InputMismatchException withMessage = new InputMismatchException("输入的不是整数");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);

        section("constructors-null-message");
        InputMismatchException nullMessage = new InputMismatchException((String) null);
        System.out.println("getMessage() -> " + nullMessage.getMessage());
        System.out.println("消息允许为 null -> " + (nullMessage.getMessage() == null));

        section("scanner-mismatch");
        Scanner scanner = new Scanner("abc");
        try {
            scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("读取 int 遇到 \"abc\" 抛出 -> " + e.getClass().getName());
            System.out.println("是 NoSuchElementException 的子类 -> "
                    + (e instanceof java.util.NoSuchElementException));
        }
        System.out.println("出错后 next() 仍能读到原 token -> " + scanner.next());

        section("scanner-out-of-range");
        Scanner big = new Scanner("99999999999999999999");
        try {
            big.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("超出 int 范围也会抛出 InputMismatchException -> "
                    + (e instanceof InputMismatchException));
        }

        section("scanner-ok");
        Scanner ok = new Scanner("42 7");
        System.out.println("正常输入 -> " + ok.nextInt() + ", " + ok.nextInt());
    }
}

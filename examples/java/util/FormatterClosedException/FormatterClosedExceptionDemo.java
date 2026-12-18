import java.util.Formatter;
import java.util.FormatterClosedException;

/**
 * FormatterClosedException 示例：构造器与关闭后的 Formatter 操作。
 */
public class FormatterClosedExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructors-no-arg");
        FormatterClosedException e = new FormatterClosedException();
        System.out.println("getMessage() -> " + e.getMessage());
        System.out.println("getCause()   -> " + e.getCause());
        System.out.println("toString()   -> " + e);

        section("formatter-format-after-close");
        Formatter formatter = new Formatter();
        formatter.format("关闭前写入: %s", "ok");
        System.out.println("关闭前 -> " + formatter);
        formatter.close();
        try {
            formatter.format("%s", "x");
        } catch (FormatterClosedException ex) {
            System.out.println("关闭后 format() 抛出 -> " + ex.getClass().getName());
            System.out.println("是 IllegalStateException -> " + (ex instanceof IllegalStateException));
        }

        section("formatter-out-after-close");
        Formatter closed = new Formatter();
        closed.close();
        try {
            closed.out();
        } catch (FormatterClosedException ex) {
            System.out.println("关闭后 out() 抛出 -> " + ex.getClass().getName());
        }

        section("throw-and-catch");
        try {
            throw new FormatterClosedException();
        } catch (IllegalStateException ex) {
            System.out.println("按 IllegalStateException 捕获 -> " + ex.getClass().getName());
        }
    }
}

import java.io.IOException;
import java.io.StringWriter;

/** Appendable：用 StringBuilder / StringWriter 演示三个 append 重载、链式返回与边界异常 */
public class AppendableBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws IOException {
        section("intro");
        Appendable out = new StringBuilder();
        out.append("hello");
        out.append(' ');
        out.append("world");
        System.out.println("拼接结果: " + out);

        section("append-charsequence");
        Appendable buffer = new StringBuilder();
        buffer.append((CharSequence) null);
        buffer.append("|");
        buffer.append("abc");
        System.out.println("null 追加成四个字符: " + buffer);

        section("append-subsequence");
        StringBuilder sb = new StringBuilder();
        sb.append("hello world", 6, 11);
        System.out.println("截取子序列: " + sb);

        section("append-char");
        StringBuilder sb2 = new StringBuilder("ab");
        sb2.append('c');
        sb2.append('d');
        System.out.println("追加字符: " + sb2);

        section("append-chaining");
        Appendable a = new StringBuilder();
        Appendable same = a.append("x").append('y').append("z");
        System.out.println("链式结果: " + a + "，返回的是自身: " + (a == same));

        section("append-index-out-of-range");
        StringBuilder sb3 = new StringBuilder();
        try {
            sb3.append("abc", 2, 1);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("start > end 抛出: " + e.getClass().getSimpleName());
        }
        try {
            sb3.append("abc", 0, 4);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("end 超过长度抛出: " + e.getClass().getSimpleName());
        }
        try {
            sb3.append("abc", -1, 2);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("start 为负抛出: " + e.getClass().getSimpleName());
        }

        section("append-writer");
        StringWriter writer = new StringWriter();
        writer.append("编号=").append("7").append("，");
        writer.append("片段", 0, 2);
        System.out.println("StringWriter 结果: " + writer.toString());
        System.out.println("append 返回的是 writer 自身: " + (writer.append("") == writer));
    }
}

import java.io.IOException;
import java.io.StringReader;
import java.nio.CharBuffer;

/**
 * Readable 类页与 read 成员页示例。
 */
public class ReadableBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class CharArrayReadable implements Readable {
        private final char[] source;
        private int pos;

        CharArrayReadable(String text) {
            this.source = text.toCharArray();
        }

        public int read(CharBuffer cb) throws IOException {
            if (cb == null) {
                throw new NullPointerException("cb");
            }
            if (pos >= source.length) {
                return -1;
            }
            int room = cb.remaining();
            int n = Math.min(room, source.length - pos);
            cb.put(source, pos, n);
            pos += n;
            return n;
        }
    }

    public static void main(String[] args) throws IOException {
        section("read-string-reader");
        Readable readable = new StringReader("hello");
        CharBuffer buffer = CharBuffer.allocate(5);
        int count = readable.read(buffer);
        System.out.println("首次 read 返回 -> " + count);
        System.out.println("position -> " + buffer.position() + ", limit -> " + buffer.limit());
        buffer.flip();
        System.out.println("读到的内容 -> " + buffer.toString());

        section("read-own-implementation");
        Readable source = new CharArrayReadable("abcdef");
        CharBuffer small = CharBuffer.allocate(2);
        System.out.println("分段读取 -> " + source.read(small));
        small.flip();
        System.out.println("第一段 -> " + small);
        small.clear();
        System.out.println("分段读取 -> " + source.read(small));
        small.flip();
        System.out.println("第二段 -> " + small);
        small.clear();
        System.out.println("分段读取 -> " + source.read(small));
        small.flip();
        System.out.println("第三段 -> " + small);
        small.clear();
        System.out.println("读到末尾 -> " + source.read(small));

        section("read-at-end");
        Readable empty = new StringReader("");
        CharBuffer cb = CharBuffer.allocate(4);
        System.out.println("空源的返回值 -> " + empty.read(cb));
        System.out.println("position 保持不变 -> " + cb.position());

        section("read-null-buffer");
        Readable r = new StringReader("abc");
        try {
            r.read(null);
        } catch (NullPointerException e) {
            System.out.println("传给 read 的 buffer 为 null -> NullPointerException");
        }

        section("read-only-buffer");
        CharBuffer readOnly = CharBuffer.wrap(new char[] {'a', 'b', 'c'}).asReadOnlyBuffer();
        try {
            new StringReader("xyz").read(readOnly);
        } catch (java.nio.ReadOnlyBufferException e) {
            System.out.println("只读 buffer -> " + e.getClass().getName());
        }

        section("read-via-reader");
        java.io.Reader reader = new StringReader("abc");
        CharBuffer dst = CharBuffer.allocate(8);
        int n = reader.read(dst);
        dst.flip();
        System.out.println("Reader.read 返回 -> " + n + "，内容 -> " + dst);
    }
}

/** StringBuffer 的 substring、toString、trimToSize 示例 */
public class StringBufferJob043 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("substring-basic");
        StringBuffer sb = new StringBuffer("Hello, World");
        System.out.println("substring(7)    -> " + sb.substring(7));
        System.out.println("substring(0, 5) -> " + sb.substring(0, 5));
        System.out.println("空区间 substring(5, 5) -> [" + sb.substring(5, 5) + "]");
        System.out.println("substring(length()) -> [" + sb.substring(sb.length()) + "]");
        System.out.println("原缓冲区不变 -> " + sb);
        String cut = sb.substring(0, 5);
        sb.append("!");
        System.out.println("之后修改缓冲区，截取结果仍是 -> " + cut);

        section("substring-bounds");
        StringBuffer bounds = new StringBuffer("abc");
        try {
            bounds.substring(-1);
        } catch (StringIndexOutOfBoundsException ex) {
            System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
        }
        try {
            bounds.substring(4);
        } catch (StringIndexOutOfBoundsException ex) {
            System.out.println("start > length() -> " + ex.getClass().getSimpleName());
        }
        try {
            bounds.substring(0, 4);
        } catch (StringIndexOutOfBoundsException ex) {
            System.out.println("end > length() -> " + ex.getClass().getSimpleName());
        }
        try {
            bounds.substring(2, 1);
        } catch (StringIndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getSimpleName());
        }
        try {
            bounds.substring(0, -1);
        } catch (StringIndexOutOfBoundsException ex) {
            System.out.println("end < 0 -> " + ex.getClass().getSimpleName());
        }

        section("toString-basic");
        StringBuffer text = new StringBuffer("abc");
        String first = text.toString();
        System.out.println("toString() -> " + first);
        System.out.println("是 String 实例 -> " + (first instanceof String));
        text.append("def");
        String second = text.toString();
        System.out.println("append 后 toString() -> " + second);
        System.out.println("之前的字符串快照不变 -> " + first);
        System.out.println("两个结果内容不同 -> " + !first.equals(second));
        System.out.println("空缓冲区 toString() -> [" + new StringBuffer().toString() + "]");
        System.out.println("再次 toString() 内容相等 -> " + second.equals(text.toString()));

        section("trimToSize-basic");
        StringBuffer trimmed = new StringBuffer(100);
        trimmed.append("hello");
        int capBefore = trimmed.capacity();
        System.out.println("length -> " + trimmed.length() + "，capacity 起点 -> " + capBefore);
        trimmed.trimToSize();
        int capAfter = trimmed.capacity();
        System.out.println("trimToSize 后 capacity -> " + capAfter);
        System.out.println("capacity 缩减到 length -> " + (capAfter == trimmed.length()));
        System.out.println("内容不变 -> " + trimmed);
        trimmed.trimToSize();
        System.out.println("再次 trimToSize 后 capacity -> " + trimmed.capacity());
        trimmed.append(" world");
        System.out.println("修剪后仍可继续追加 -> " + trimmed);

        section("trimToSize-empty");
        StringBuffer empty = new StringBuffer(32);
        System.out.println("空缓冲区初始 capacity -> " + empty.capacity());
        empty.trimToSize();
        System.out.println("trimToSize 后 capacity -> " + empty.capacity() + "，length -> " + empty.length());
    }
}

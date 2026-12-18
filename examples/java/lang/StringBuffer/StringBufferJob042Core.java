public class StringBufferJob042Core {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        {
        StringBuffer appended = new StringBuffer("start");
        appended.append("le");
        System.out.println("append(\"le\") -> " + appended);
        StringBuffer inserted = new StringBuffer("start");
        inserted.insert(4, "le");
        System.out.println("insert(4, \"le\") -> " + inserted);
        StringBuffer chained = new StringBuffer();
        chained.append("a").append(1).append(true);
        System.out.println("链式调用 -> " + chained);
        StringBuffer reversed = new StringBuffer("abc").reverse();
        System.out.println("reverse -> " + reversed);

        }
        section("constructors-default");
        {
        StringBuffer sb = new StringBuffer();
        System.out.println("length -> " + sb.length());
        System.out.println("capacity -> " + sb.capacity());
        System.out.println("toString -> [" + sb + "]");

        }
        section("constructors-capacity");
        {
        StringBuffer sb = new StringBuffer(64);
        System.out.println("length -> " + sb.length() + "，capacity -> " + sb.capacity());
        try {
            new StringBuffer(-1);
        } catch (NegativeArraySizeException ex) {
            System.out.println("负容量 -> " + ex.getClass().getName());
        }

        }
        section("constructors-string");
        {
        StringBuffer sb = new StringBuffer("hello");
        System.out.println("内容 -> " + sb + "，length -> " + sb.length() + "，capacity -> " + sb.capacity());
        try {
            new StringBuffer((String) null);
        } catch (NullPointerException ex) {
            System.out.println("null 字符串 -> " + ex.getClass().getSimpleName());
        }

        }
        section("constructors-charsequence");
        {
        CharSequence seq = new StringBuilder("abc");
        StringBuffer sb = new StringBuffer(seq);
        System.out.println("内容 -> " + sb + "，length -> " + sb.length() + "，capacity -> " + sb.capacity());
        StringBuffer empty = new StringBuffer("");
        System.out.println("空序列 length -> " + empty.length() + "，capacity -> " + empty.capacity());

        }
        section("append-types");
        {
        StringBuffer sb = new StringBuffer();
        StringBuffer same = sb.append("str").append('!').append(42).append(3L)
                .append(true).append(1.5f).append(2.5d);
        System.out.println("结果 -> " + sb);
        System.out.println("返回的是原对象 -> " + (same == sb));

        }
        section("append-null");
        {
        StringBuffer sb = new StringBuffer();
        sb.append((String) null).append('|').append((StringBuffer) null).append('|')
                .append((CharSequence) null).append('|').append((Object) null);
        System.out.println(sb);

        }
        section("append-array-slice");
        {
        StringBuffer sb = new StringBuffer("x");
        sb.append(new char[] {'a', 'b', 'c', 'd'}, 1, 2);
        System.out.println("char[] 切片 -> " + sb);
        StringBuffer all = new StringBuffer();
        all.append(new char[] {'h', 'i'});
        System.out.println("整个 char[] -> " + all);

        }
        section("append-charsequence-slice");
        {
        StringBuffer sb = new StringBuffer("x");
        sb.append(new StringBuilder("hello"), 1, 4);
        System.out.println("CharSequence 切片 -> " + sb);
        try {
            sb.append("abc", 2, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.append("abc", 0, 5);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("end > length -> " + ex.getClass().getSimpleName());
        }

        }
        section("append-array-oob");
        {
        StringBuffer sb = new StringBuffer("x");
        try {
            sb.append(new char[] {'a', 'b'}, 1, 5);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("偏移越界 -> " + ex.getClass().getName()
                    + "，是 IndexOutOfBoundsException -> " + (ex instanceof IndexOutOfBoundsException));
        }
        try {
            sb.append((char[]) null);
        } catch (NullPointerException ex) {
            System.out.println("null 数组 -> " + ex.getClass().getSimpleName());
        }
        System.out.println("失败的调用没有改动内容 -> " + sb);

        }
        section("appendCodePoint-basic");
        {
        StringBuffer sb = new StringBuffer("A");
        StringBuffer same = sb.appendCodePoint(0x1F600);
        System.out.println("内容 -> " + sb);
        System.out.println("length -> " + sb.length() + "，返回原对象 -> " + (same == sb));
        System.out.println("codePointAt(1) -> " + sb.codePointAt(1));
        StringBuffer bmp = new StringBuffer();
        bmp.appendCodePoint('中');
        System.out.println("BMP 码点 length -> " + bmp.length() + "，内容 -> " + bmp);

        }
        section("appendCodePoint-invalid");
        {
        StringBuffer sb = new StringBuffer("x");
        try {
            sb.appendCodePoint(-1);
        } catch (IllegalArgumentException ex) {
            System.out.println("-1 -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.appendCodePoint(0x110000);
        } catch (IllegalArgumentException ex) {
            System.out.println("0x110000 -> " + ex.getClass().getSimpleName());
        }
        System.out.println("失败后内容不变 -> " + sb);

        }
        section("capacity-basic");
        {
        StringBuffer sb = new StringBuffer();
        System.out.println("初始 length -> " + sb.length() + "，capacity -> " + sb.capacity());
        sb.append("hello");
        System.out.println("append 后 length -> " + sb.length() + "，capacity -> " + sb.capacity());
        StringBuffer fromString = new StringBuffer("hello");
        System.out.println("new StringBuffer(\"hello\") capacity -> " + fromString.capacity());

        }
        section("capacity-growth");
        {
        StringBuffer sb = new StringBuffer();
        sb.append("0123456789");
        System.out.println("长度 10 -> capacity " + sb.capacity());
        sb.append("0123456789");
        System.out.println("长度 20 -> capacity " + sb.capacity());
        sb.ensureCapacity(100);
        System.out.println("ensureCapacity(100) 后 capacity -> " + sb.capacity());

        }
        section("ensureCapacity-basic");
        {
        StringBuffer sb = new StringBuffer();
        System.out.println("初始 capacity -> " + sb.capacity());
        sb.ensureCapacity(100);
        System.out.println("ensureCapacity(100) -> " + sb.capacity());
        sb.ensureCapacity(50);
        System.out.println("ensureCapacity(50) 后不变 -> " + sb.capacity());
        sb.ensureCapacity(0);
        sb.ensureCapacity(-5);
        System.out.println("非正参数不动 -> " + sb.capacity() + "，length 仍为 " + sb.length());

        }
        section("ensureCapacity-growth-rule");
        {
        StringBuffer small = new StringBuffer(10);
        small.ensureCapacity(11);
        System.out.println("10 扩到 11，按两倍加二 -> " + small.capacity());
        StringBuffer large = new StringBuffer(10);
        large.ensureCapacity(100);
        System.out.println("10 扩到 100 -> " + large.capacity());

        }
        section("length-basic");
        {
        StringBuffer sb = new StringBuffer();
        System.out.println("空 -> " + sb.length());
        sb.append("hello");
        System.out.println("append hello -> " + sb.length());
        sb.appendCodePoint(0x1F600);
        System.out.println("追加一个增补字符 -> " + sb.length());
        sb.delete(0, 5);
        System.out.println("delete(0,5) 后 -> " + sb.length());

        }
        section("length-vs-capacity");
        {
        StringBuffer sb = new StringBuffer(100);
        System.out.println("capacity 100、尚未写入 -> length " + sb.length() + "，capacity " + sb.capacity());
        sb.append("abc");
        System.out.println("写入 3 个字符 -> length " + sb.length() + "，capacity " + sb.capacity());

        }
        section("setLength-basic");
        {
        StringBuffer sb = new StringBuffer("hello");
        sb.setLength(3);
        System.out.println("setLength(3) -> " + sb + "，length " + sb.length());
        sb.setLength(5);
        System.out.println("setLength(5) 后 length -> " + sb.length());
        System.out.println("补出来的字符码 -> " + (int) sb.charAt(3) + ", " + (int) sb.charAt(4));
        System.out.println("内容是否以 NUL 补齐 -> " + (sb.charAt(3) == '\0'));

        }
        section("setLength-invalid");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.setLength(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("负数 -> " + ex.getClass().getName());
        }
        System.out.println("失败后不变 -> " + sb + "，length " + sb.length());

        }
        section("setCharAt-basic");
        {
        StringBuffer sb = new StringBuffer("hello");
        sb.setCharAt(0, 'H');
        sb.setCharAt(4, '!');
        System.out.println("修改后 -> " + sb);
        try {
            sb.setCharAt(5, 'x');
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index == length -> " + ex.getClass().getName());
        }

        }
        section("setCharAt-invalid");
        {
        StringBuffer sb = new StringBuffer("hi");
        try {
            sb.setCharAt(-1, 'x');
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index < 0 -> " + ex.getClass().getSimpleName());
        }
        System.out.println("不变 -> " + sb);

        }
        section("reverse-basic");
        {
        StringBuffer sb = new StringBuffer("abcdef");
        StringBuffer same = sb.reverse();
        System.out.println("reverse -> " + sb);
        System.out.println("返回原对象 -> " + (same == sb));
        System.out.println("再 reverse 回来 -> " + sb.reverse());

        }
        section("reverse-surrogate");
        {
        StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        System.out.println("初始 length -> " + sb.length());
        sb.reverse();
        System.out.println("逆转后内容 -> " + sb);
        System.out.println("逆转后 codePointAt(1) -> " + Integer.toHexString(sb.codePointAt(1)).toUpperCase());
        StringBuffer unpaired = new StringBuffer();
        unpaired.append('\uDC00').append('\uD800');
        unpaired.reverse();
        System.out.println("孤立代理逆转后 codePointAt(0) -> "
                + Integer.toHexString(unpaired.codePointAt(0)).toUpperCase() + "（合法代理对）");

        }
    }
}

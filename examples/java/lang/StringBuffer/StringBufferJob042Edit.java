import java.util.Arrays;

public class StringBufferJob042Edit {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("charAt-basic");
        {
        StringBuffer sb = new StringBuffer("hello");
        System.out.println("charAt(0) -> " + sb.charAt(0));
        System.out.println("charAt(4) -> " + sb.charAt(4));
        StringBuffer emoji = new StringBuffer("A").appendCodePoint(0x1F600);
        System.out.println("length -> " + emoji.length());
        System.out.println("charAt(1) 是高代理 -> " + Integer.toHexString(emoji.charAt(1)).toUpperCase());
        System.out.println("charAt(2) 是低代理 -> " + Integer.toHexString(emoji.charAt(2)).toUpperCase());

        }
        section("charAt-bounds");
        {
        StringBuffer sb = new StringBuffer("hi");
        try {
            sb.charAt(2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("charAt(length) -> " + ex.getClass().getName());
        }
        try {
            sb.charAt(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("charAt(-1) -> " + ex.getClass().getSimpleName());
        }
        StringBuffer empty = new StringBuffer();
        try {
            empty.charAt(0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("空缓冲 charAt(0) -> " + ex.getClass().getSimpleName());
        }

        }
        section("delete-basic");
        {
        StringBuffer sb = new StringBuffer("abcdef");
        StringBuffer same = sb.delete(1, 4);
        System.out.println("delete(1,4) -> " + sb);
        System.out.println("返回原对象 -> " + (same == sb));
        StringBuffer sb2 = new StringBuffer("abcdef");
        sb2.delete(3, 3);
        System.out.println("delete(3,3) 空区间 -> " + sb2);
        sb2.delete(2, 100);
        System.out.println("end 超过 length 自动截到末尾 -> " + sb2);

        }
        section("delete-invalid");
        {
        StringBuffer sb = new StringBuffer("abcdef");
        try {
            sb.delete(4, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getName());
        }
        try {
            sb.delete(-1, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.delete(10, 12);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > length -> " + ex.getClass().getSimpleName());
        }
        System.out.println("失败后不变 -> " + sb);

        }
        section("deleteCharAt-basic");
        {
        StringBuffer sb = new StringBuffer("hello");
        StringBuffer same = sb.deleteCharAt(1);
        System.out.println("deleteCharAt(1) -> " + sb);
        System.out.println("返回原对象 -> " + (same == sb));
        sb.deleteCharAt(sb.length() - 1);
        System.out.println("删掉最后一个 -> " + sb);

        }
        section("deleteCharAt-surrogate");
        {
        StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        System.out.println("初始 length -> " + sb.length());
        sb.deleteCharAt(1);
        System.out.println("删掉高代理后 length -> " + sb.length()
                + "，剩下的是孤立低代理 -> " + (sb.charAt(1) == '\uDE00'));
        StringBuffer whole = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
        int index = 1;
        int count = Character.charCount(whole.codePointAt(index));
        whole.delete(index, index + count);
        System.out.println("按 Character.charCount 删整个字符 -> " + whole + "，length " + whole.length());

        }
        section("deleteCharAt-invalid");
        {
        StringBuffer sb = new StringBuffer("ab");
        try {
            sb.deleteCharAt(2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index == length -> " + ex.getClass().getName());
        }
        try {
            sb.deleteCharAt(-1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("index < 0 -> " + ex.getClass().getSimpleName());
        }
        System.out.println("不变 -> " + sb);

        }
        section("getChars-basic");
        {
        StringBuffer sb = new StringBuffer("hello world");
        char[] dst = new char[5];
        sb.getChars(0, 5, dst, 0);
        System.out.println("复制前 5 个 -> " + new String(dst));
        char[] part = new char[7];
        Arrays.fill(part, '.');
        sb.getChars(6, 11, part, 2);
        System.out.println("带偏移复制 -> " + new String(part));

        }
        section("getChars-invalid");
        {
        StringBuffer sb = new StringBuffer("hello");
        char[] dst = new char[3];
        try {
            sb.getChars(-1, 3, dst, 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("srcBegin < 0 -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.getChars(4, 2, dst, 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("srcBegin > srcEnd -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.getChars(0, 5, dst, 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("目标数组放不下 -> " + ex.getClass().getName());
        }

        }
        section("getChars-dstBegin-invalid");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.getChars(0, 3, new char[3], -1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("dstBegin < 0 -> " + ex.getClass().getName());
        }
        try {
            sb.getChars(0, 4, new char[10], 0);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("srcEnd > length() -> " + ex.getClass().getSimpleName());
        }

        }
        section("indexOf-basic");
        {
        StringBuffer sb = new StringBuffer("banana");
        System.out.println("indexOf(\"an\") -> " + sb.indexOf("an"));
        System.out.println("indexOf(\"an\", 2) -> " + sb.indexOf("an", 2));
        System.out.println("indexOf(\"z\") -> " + sb.indexOf("z"));
        System.out.println("indexOf(\"\") -> " + sb.indexOf(""));
        System.out.println("indexOf(\"a\", 100) -> " + sb.indexOf("a", 100));
        System.out.println("indexOf(\"a\", -5) -> " + sb.indexOf("a", -5));

        }
        section("indexOf-empty");
        {
        StringBuffer sb = new StringBuffer("abc");
        System.out.println("indexOf(\"\", 2) -> " + sb.indexOf("", 2));
        System.out.println("indexOf(\"\", 10) -> " + sb.indexOf("", 10));
        try {
            sb.indexOf(null);
        } catch (NullPointerException ex) {
            System.out.println("null 子串 -> " + ex.getClass().getSimpleName());
        }

        }
        section("lastIndexOf-basic");
        {
        StringBuffer sb = new StringBuffer("banana");
        System.out.println("lastIndexOf(\"an\") -> " + sb.lastIndexOf("an"));
        System.out.println("lastIndexOf(\"a\") -> " + sb.lastIndexOf("a"));
        System.out.println("lastIndexOf(\"a\", 4) -> " + sb.lastIndexOf("a", 4));
        System.out.println("lastIndexOf(\"a\", 100) -> " + sb.lastIndexOf("a", 100));
        System.out.println("lastIndexOf(\"z\") -> " + sb.lastIndexOf("z"));
        System.out.println("lastIndexOf(\"\") -> " + sb.lastIndexOf(""));

        }
        section("lastIndexOf-empty");
        {
        StringBuffer sb = new StringBuffer("abc");
        System.out.println("lastIndexOf(\"\", 2) -> " + sb.lastIndexOf("", 2));
        System.out.println("lastIndexOf(\"\", 10) -> " + sb.lastIndexOf("", 10));
        System.out.println("lastIndexOf(\"\", -1) -> " + sb.lastIndexOf("", -1));
        System.out.println("lastIndexOf(\"a\", -1) -> " + sb.lastIndexOf("a", -1));

        }
        section("insert-basic");
        {
        StringBuffer sb = new StringBuffer("start");
        StringBuffer same = sb.insert(5, "le");
        System.out.println("insert(5, \"le\") -> " + sb);
        System.out.println("返回原对象 -> " + (same == sb));
        sb.insert(0, '[').insert(sb.length(), ']');
        System.out.println("插到头尾 -> " + sb);

        }
        section("insert-types");
        {
        StringBuffer sb = new StringBuffer("abc");
        sb.insert(1, 42);
        System.out.println("插入 int -> " + sb);
        sb.insert(0, true);
        System.out.println("插入 boolean -> " + sb);
        sb.insert(sb.length(), 3.5d);
        System.out.println("插入 double -> " + sb);
        sb.insert(0, new char[] {'X', 'Y'});
        System.out.println("插入 char[] -> " + sb);

        }
        section("insert-slice");
        {
        StringBuffer sb = new StringBuffer("ab");
        sb.insert(1, new char[] {'1', '2', '3', '4'}, 1, 2);
        System.out.println("插入 char[] 切片 -> " + sb);
        sb.insert(sb.length(), new StringBuilder("hello"), 1, 3);
        System.out.println("插入 CharSequence 子序列 -> " + sb);

        }
        section("insert-null");
        {
        StringBuffer sb = new StringBuffer("ab");
        sb.insert(1, (String) null);
        System.out.println("插入 null 字符串 -> " + sb);
        sb.insert(0, (Object) null);
        System.out.println("插入 null 对象 -> " + sb);
        sb.insert(sb.length(), (CharSequence) null);
        System.out.println("插入 null CharSequence -> " + sb);
        sb.insert(0, (CharSequence) null, 0, 2);
        System.out.println("null 按 \"null\" 取前两个 -> " + sb);

        }
        section("insert-invalid");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.insert(4, "x");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("offset > length -> " + ex.getClass().getName());
        }
        try {
            sb.insert(-1, 'x');
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("offset < 0 -> " + ex.getClass().getName());
        }
        try {
            sb.insert(0, "hello", 3, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.insert(0, new char[] {'a', 'b'}, 1, 5);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("char[] 切片越界 -> " + ex.getClass().getName());
        }
        System.out.println("失败后不变 -> " + sb);

        }
        section("replace-basic");
        {
        StringBuffer sb = new StringBuffer("abcdef");
        StringBuffer same = sb.replace(1, 4, "XY");
        System.out.println("replace(1,4,\"XY\") -> " + sb);
        System.out.println("返回原对象 -> " + (same == sb));
        StringBuffer sb2 = new StringBuffer("abcdef");
        sb2.replace(2, 100, "Z");
        System.out.println("end 超过 length -> " + sb2);
        StringBuffer sb3 = new StringBuffer("abc");
        sb3.replace(1, 1, "XY");
        System.out.println("空区间即插入 -> " + sb3);

        }
        section("replace-invalid");
        {
        StringBuffer sb = new StringBuffer("abc");
        try {
            sb.replace(-1, 2, "x");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start < 0 -> " + ex.getClass().getName());
        }
        try {
            sb.replace(2, 1, "x");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.replace(4, 5, "x");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > length -> " + ex.getClass().getSimpleName());
        }
        System.out.println("失败后不变 -> " + sb);

        }
        section("subSequence-basic");
        {
        StringBuffer sb = new StringBuffer("hello world");
        CharSequence sub = sb.subSequence(0, 5);
        System.out.println("subSequence(0,5) -> " + sub);
        System.out.println("subSequence(6,11) -> " + sb.subSequence(6, 11));
        sb.setCharAt(0, 'H');
        System.out.println("修改原缓冲后再看摘出来的序列 -> " + sub);
        System.out.println("原缓冲 -> " + sb);

        }
        section("subSequence-invalid");
        {
        StringBuffer sb = new StringBuffer("hello");
        try {
            sb.subSequence(-1, 2);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start < 0 -> " + ex.getClass().getName());
        }
        try {
            sb.subSequence(2, 1);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("start > end -> " + ex.getClass().getSimpleName());
        }
        try {
            sb.subSequence(0, 6);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("end > length -> " + ex.getClass().getSimpleName());
        }

        }
    }
}

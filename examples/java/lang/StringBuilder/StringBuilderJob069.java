public class StringBuilderJob069 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("class-overview");
        {
            StringBuilder appended = new StringBuilder("start");
            appended.append("le");
            System.out.println("append(\"le\") -> " + appended);
            StringBuilder inserted = new StringBuilder("start");
            inserted.insert(4, "le");
            System.out.println("insert(4, \"le\") -> " + inserted);
            StringBuilder chain = new StringBuilder();
            chain.append('x').append(1).append(true).append(2.5);
            System.out.println("链式调用 -> " + chain);
            System.out.println("length -> " + chain.length() + ", capacity -> " + chain.capacity());
        }
        section("constructors-default");
        {
            StringBuilder sb = new StringBuilder();
            System.out.println("length -> " + sb.length());
            System.out.println("capacity -> " + sb.capacity());
            System.out.println("toString -> [" + sb + "]");
        }
        section("constructors-capacity");
        {
            StringBuilder sb = new StringBuilder(64);
            System.out.println("length -> " + sb.length() + ", capacity -> " + sb.capacity());
            try {
                new StringBuilder(-1);
            } catch (NegativeArraySizeException ex) {
                System.out.println("负容量 -> " + ex.getClass().getName());
            }
        }
        section("constructors-string");
        {
            StringBuilder sb = new StringBuilder("hello");
            System.out.println("内容 -> " + sb + ", length -> " + sb.length() + ", capacity -> " + sb.capacity());
            try {
                new StringBuilder((String) null);
            } catch (NullPointerException ex) {
                System.out.println("null 字符串 -> " + ex.getClass().getSimpleName());
            }
        }
        section("constructors-charsequence");
        {
            CharSequence seq = new StringBuffer("abc");
            StringBuilder sb = new StringBuilder(seq);
            System.out.println("内容 -> " + sb + ", length -> " + sb.length() + ", capacity -> " + sb.capacity());
            StringBuilder empty = new StringBuilder("");
            System.out.println("空字符串 length -> " + empty.length() + ", capacity -> " + empty.capacity());
            try {
                new StringBuilder((CharSequence) null);
            } catch (NullPointerException ex) {
                System.out.println("null 序列 -> " + ex.getClass().getSimpleName());
            }
        }
        section("append-types");
        {
            StringBuilder sb = new StringBuilder();
            StringBuilder same = sb.append("str").append('!').append(42).append(3L)
                    .append(true).append(1.5f).append(2.5d);
            System.out.println("结果 -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
        }
        section("append-null");
        {
            StringBuilder sb = new StringBuilder();
            sb.append((String) null).append('|').append((StringBuffer) null).append('|')
                    .append((CharSequence) null).append('|').append((Object) null);
            System.out.println(sb);
        }
        section("append-array-slice");
        {
            StringBuilder sb = new StringBuilder("x");
            sb.append(new char[] {'a', 'b', 'c', 'd'}, 1, 2);
            System.out.println("char[] 切片 -> " + sb);
            StringBuilder all = new StringBuilder();
            all.append(new char[] {'h', 'i'});
            System.out.println("整个 char[] -> " + all);
        }
        section("append-charsequence-slice");
        {
            StringBuilder sb = new StringBuilder("x");
            sb.append(new StringBuilder("hello"), 1, 4);
            System.out.println("CharSequence 切片 -> " + sb);
            sb.append((CharSequence) null, 0, 4);
            System.out.println("null 切片 -> " + sb);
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
            StringBuilder sb = new StringBuilder("x");
            try {
                sb.append(new char[] {'a', 'b'}, 1, 5);
            } catch (IndexOutOfBoundsException ex) {
                System.out.println("偏移越界 -> " + ex.getClass().getName()
                        + ", 是 IndexOutOfBoundsException -> " + (ex instanceof IndexOutOfBoundsException));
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
            StringBuilder sb = new StringBuilder();
            StringBuilder same = sb.appendCodePoint(65).appendCodePoint(0x1F600);
            System.out.println("length -> " + sb.length());
            System.out.println("内容 -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
            System.out.println("codePointAt(1) -> U+" + Integer.toHexString(sb.codePointAt(1)).toUpperCase());
        }
        section("appendCodePoint-invalid");
        {
            StringBuilder sb = new StringBuilder("x");
            try {
                sb.appendCodePoint(-1);
            } catch (IllegalArgumentException ex) {
                System.out.println("负码点 -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.appendCodePoint(0x110000);
            } catch (IllegalArgumentException ex) {
                System.out.println("超出范围 -> " + ex.getClass().getSimpleName());
            }
            System.out.println("失败的调用没有改动内容 -> " + sb);
        }
        section("delete-basic");
        {
            StringBuilder sb = new StringBuilder("abcdef");
            StringBuilder same = sb.delete(1, 4);
            System.out.println("delete(1, 4) -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
            sb.delete(2, 2);
            System.out.println("等长区间无变化 -> " + sb);
            sb.delete(1, 100);
            System.out.println("end 超过长度 -> " + sb);
        }
        section("delete-bounds");
        {
            StringBuilder sb = new StringBuilder("abc");
            try {
                sb.delete(-1, 2);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.delete(2, 1);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("start > end -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.delete(4, 5);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("start > length -> " + ex.getClass().getSimpleName());
            }
            System.out.println("失败的调用没有改动内容 -> " + sb);
        }
        section("deleteCharAt-basic");
        {
            StringBuilder sb = new StringBuilder("abc");
            StringBuilder same = sb.deleteCharAt(1);
            System.out.println("deleteCharAt(1) -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
        }
        section("deleteCharAt-supplementary");
        {
            StringBuilder sb = new StringBuilder("a\uD83D\uDE00b");
            System.out.println("原始 length -> " + sb.length());
            sb.deleteCharAt(1);
            System.out.println("删掉高代理后 length -> " + sb.length());
            System.out.println("下标 1 的 char -> U+" + Integer.toHexString(sb.charAt(1)).toUpperCase());
            StringBuilder whole = new StringBuilder("a\uD83D\uDE00b");
            whole.delete(1, 1 + Character.charCount(whole.codePointAt(1)));
            System.out.println("按 codePointAt 整字删除 -> " + whole);
        }
        section("deleteCharAt-bounds");
        {
            StringBuilder sb = new StringBuilder("abc");
            try {
                sb.deleteCharAt(3);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("index == length -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.deleteCharAt(-1);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("index < 0 -> " + ex.getClass().getSimpleName());
            }
        }
        section("indexOf-basic");
        {
            StringBuilder sb = new StringBuilder("ababa");
            System.out.println("indexOf(\"ba\") -> " + sb.indexOf("ba"));
            System.out.println("indexOf(\"aba\") -> " + sb.indexOf("aba"));
            System.out.println("indexOf(\"z\") -> " + sb.indexOf("z"));
            System.out.println("indexOf(\"\") -> " + sb.indexOf(""));
            StringBuilder empty = new StringBuilder();
            System.out.println("空串 indexOf(\"\") -> " + empty.indexOf(""));
        }
        section("indexOf-fromIndex");
        {
            StringBuilder sb = new StringBuilder("ababa");
            System.out.println("indexOf(\"ba\", 2) -> " + sb.indexOf("ba", 2));
            System.out.println("indexOf(\"a\", 4) -> " + sb.indexOf("a", 4));
            System.out.println("indexOf(\"a\", 10) -> " + sb.indexOf("a", 10));
            System.out.println("indexOf(\"a\", -5) -> " + sb.indexOf("a", -5));
        }
        section("lastIndexOf-basic");
        {
            StringBuilder sb = new StringBuilder("ababa");
            System.out.println("lastIndexOf(\"ba\") -> " + sb.lastIndexOf("ba"));
            System.out.println("lastIndexOf(\"ab\") -> " + sb.lastIndexOf("ab"));
            System.out.println("lastIndexOf(\"z\") -> " + sb.lastIndexOf("z"));
            System.out.println("lastIndexOf(\"\") -> " + sb.lastIndexOf(""));
        }
        section("lastIndexOf-fromIndex");
        {
            StringBuilder sb = new StringBuilder("ababa");
            System.out.println("lastIndexOf(\"ba\", 2) -> " + sb.lastIndexOf("ba", 2));
            System.out.println("lastIndexOf(\"ba\", 0) -> " + sb.lastIndexOf("ba", 0));
            System.out.println("lastIndexOf(\"a\", 100) -> " + sb.lastIndexOf("a", 100));
            System.out.println("lastIndexOf(\"a\", -1) -> " + sb.lastIndexOf("a", -1));
        }
        section("insert-types");
        {
            StringBuilder sb = new StringBuilder("ab");
            StringBuilder same = sb.insert(1, 42);
            System.out.println("insert int -> " + sb);
            sb.insert(sb.length(), '!');
            System.out.println("insert char 到末尾 -> " + sb);
            sb.insert(0, true);
            System.out.println("insert boolean -> " + sb);
            sb.insert(0, 10L).insert(0, 1.5f).insert(0, 2.5d)
                    .insert(0, (Object) null).insert(0, new char[] {'x', 'y'});
            System.out.println("混合插入 -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
        }
        section("insert-null");
        {
            StringBuilder sb = new StringBuilder("ab");
            sb.insert(1, (String) null);
            System.out.println("insert null String -> " + sb);
            sb.insert(0, (CharSequence) null);
            System.out.println("insert null CharSequence -> " + sb);
            sb.insert(0, (Object) null);
            System.out.println("insert null Object -> " + sb);
        }
        section("insert-charsequence-slice");
        {
            StringBuilder sb = new StringBuilder("x");
            sb.insert(1, new StringBuilder("hello"), 1, 4);
            System.out.println("CharSequence 切片 -> " + sb);
            try {
                sb.insert(0, "abc", 2, 1);
            } catch (IndexOutOfBoundsException ex) {
                System.out.println("start > end -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.insert(0, "abc", 0, 5);
            } catch (IndexOutOfBoundsException ex) {
                System.out.println("end > length -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.insert(10, "abc", 0, 1);
            } catch (IndexOutOfBoundsException ex) {
                System.out.println("offset > length -> " + ex.getClass().getSimpleName());
            }
        }
        section("insert-chararray-slice");
        {
            StringBuilder sb = new StringBuilder("x");
            sb.insert(1, new char[] {'a', 'b', 'c', 'd'}, 1, 2);
            System.out.println("char[] 切片 -> " + sb);
            try {
                sb.insert(1, new char[] {'a', 'b'}, 1, 5);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("offset + length 越界 -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.insert(5, new char[] {'a'}, 0, 1);
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("index > length -> " + ex.getClass().getSimpleName());
            }
        }
        section("insert-bounds");
        {
            StringBuilder sb = new StringBuilder("abc");
            try {
                sb.insert(-1, "x");
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("insert String offset < 0 -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.insert(4, "x");
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("insert String offset > length -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.insert(-1, "x".charAt(0));
            } catch (IndexOutOfBoundsException ex) {
                System.out.println("insert char offset < 0 -> " + ex.getClass().getName());
            }
            sb.insert(sb.length(), 'z');
            System.out.println("offset == length 追加到末尾 -> " + sb);
        }
        section("replace-basic");
        {
            StringBuilder sb = new StringBuilder("hello world");
            StringBuilder same = sb.replace(6, 11, "Java");
            System.out.println("replace(6, 11, \"Java\") -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
            sb.replace(0, 5, "Hi");
            System.out.println("换成更短的串 -> " + sb);
            sb.replace(2, 2, "XY");
            System.out.println("start == end 相当于插入 -> " + sb);
            sb.replace(3, 100, "!");
            System.out.println("end 超过长度 -> " + sb);
        }
        section("replace-bounds");
        {
            StringBuilder sb = new StringBuilder("abc");
            try {
                sb.replace(-1, 2, "x");
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.replace(2, 1, "x");
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("start > end -> " + ex.getClass().getSimpleName());
            }
            try {
                sb.replace(4, 5, "x");
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("start > length -> " + ex.getClass().getSimpleName());
            }
            System.out.println("失败的调用没有改动内容 -> " + sb);
        }
        section("reverse-basic");
        {
            StringBuilder sb = new StringBuilder("hello");
            StringBuilder same = sb.reverse();
            System.out.println("reverse -> " + sb);
            System.out.println("返回的是原对象 -> " + (same == sb));
            StringBuilder pal = new StringBuilder("level");
            String before = pal.toString();
            pal.reverse();
            System.out.println("回文 " + before + " 反转后相等 -> " + before.equals(pal.toString()));
            StringBuilder empty = new StringBuilder();
            System.out.println("空串 reverse -> [" + empty.reverse() + "]");
        }
        section("reverse-surrogate");
        {
            StringBuilder sb = new StringBuilder("a\uD83D\uDE00b");
            sb.reverse();
            System.out.println("length -> " + sb.length());
            System.out.println("codePointCount -> " + sb.codePointCount(0, sb.length()));
            System.out.println("charAt(1) -> U+" + Integer.toHexString(sb.charAt(1)).toUpperCase());
            System.out.println("charAt(2) -> U+" + Integer.toHexString(sb.charAt(2)).toUpperCase());
            StringBuilder lone = new StringBuilder("\uDC00\uD800");
            lone.reverse();
            System.out.println("孤立代理反转后 codePointCount -> " + lone.codePointCount(0, lone.length()));
            System.out.println("码点 -> U+" + Integer.toHexString(lone.codePointAt(0)).toUpperCase());
        }
        section("toString-basic");
        {
            StringBuilder sb = new StringBuilder("abc");
            String s = sb.toString();
            System.out.println("toString -> " + s);
            System.out.println("内容相等 -> " + s.equals("abc"));
            sb.append("d");
            System.out.println("之后 sb -> " + sb + ", 字符串 s -> " + s);
            StringBuilder empty = new StringBuilder();
            System.out.println("空构建器 toString -> [" + empty.toString() + "]");
        }
    }
}

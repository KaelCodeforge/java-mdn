public class Equals {

    // 只是打印分隔线，方便脚本把输出切成小节；业务代码里不需要
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("basic");
        String a = "hello";
        String b = "hel" + "lo";
        System.out.println("a == b            -> " + (a == b));
        System.out.println("a.equals(b)       -> " + a.equals(b));
        System.out.println("a.equals(\"HELLO\") -> " + a.equals("HELLO"));

        section("not-a-string");
        String c = new StringBuilder("hel").append("lo").toString();
        System.out.println("c == a            -> " + (c == a));
        System.out.println("c.equals(a)       -> " + c.equals(a));

        section("null");
        System.out.println("a.equals(null)    -> " + a.equals(null));
        System.out.println("Objects.equals(null, \"x\") -> " + java.util.Objects.equals(null, "x"));

        section("ignore-case");
        System.out.println("\"Hello\".equalsIgnoreCase(\"HELLO\") -> "
                + "Hello".equalsIgnoreCase("HELLO"));
    }
}

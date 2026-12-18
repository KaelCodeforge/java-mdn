public class ShortValueOfJob047 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("valueOf-string-basic");
        Short a = Short.valueOf("123");
        Short b = Short.valueOf("-32768");
        Short c = Short.valueOf("+45");
        Short d = Short.valueOf("007");
        System.out.println("Short.valueOf(\"123\")    -> " + a);
        System.out.println("Short.valueOf(\"-32768\") -> " + b);
        System.out.println("Short.valueOf(\"+45\")    -> " + c);
        System.out.println("Short.valueOf(\"007\")    -> " + d + "（按十进制解析，前导零不改变进制）");
        System.out.println("等于 new Short(\"123\")    -> " + a.equals(new Short("123")));

        section("valueOf-radix-basic");
        System.out.println("Short.valueOf(\"7fff\", 16) -> " + Short.valueOf("7fff", 16));
        System.out.println("Short.valueOf(\"1000\", 16) -> " + Short.valueOf("1000", 16));
        System.out.println("Short.valueOf(\"777\", 8)   -> " + Short.valueOf("777", 8));
        System.out.println("Short.valueOf(\"-101\", 2)  -> " + Short.valueOf("-101", 2));
        System.out.println("十六进制的 -1           -> " + Short.valueOf("-1", 16));

        section("valueOf-short-cache");
        Short x = Short.valueOf((short) 127);
        Short y = Short.valueOf((short) 127);
        Short p = Short.valueOf((short) -128);
        Short q = Short.valueOf((short) -128);
        Short big1 = Short.valueOf((short) 128);
        Short big2 = Short.valueOf((short) 128);
        System.out.println("127 两次是同一个对象     -> " + (x == y));
        System.out.println("-128 两次是同一个对象    -> " + (p == q));
        System.out.println("128 两次是同一个对象     -> " + (big1 == big2));
        System.out.println("128 用 equals 比较       -> " + big1.equals(big2));
        System.out.println("与 new Short((short) 127) 是同一个对象 -> " + (x == new Short((short) 127)));

        section("valueOf-errors");
        try {
            Short.valueOf("abc");
        } catch (NumberFormatException ex) {
            System.out.println("valueOf(\"abc\")  -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            Short.valueOf("32768");
        } catch (NumberFormatException ex) {
            System.out.println("valueOf(\"32768\") -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            Short.valueOf("zz", 16);
        } catch (NumberFormatException ex) {
            System.out.println("valueOf(\"zz\", 16) -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            Short.valueOf("10", 1);
        } catch (NumberFormatException ex) {
            System.out.println("valueOf(\"10\", 1)  -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
        try {
            Short.valueOf((String) null);
        } catch (NumberFormatException ex) {
            System.out.println("valueOf((String) null) -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
        }
    }
}

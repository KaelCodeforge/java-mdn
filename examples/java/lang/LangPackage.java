public class LangPackage {
    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("no-import");
        // String / System / Integer / Math 都在 java.lang，一个字都不用 import
        System.out.println(String.class.getName());
        System.out.println(String.class.getPackage().getName());
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Math.abs(-7));

        section("not-in-lang");
        // java.util 的类不 import 就得写全限定名
        System.out.println(java.util.Arrays.toString(new int[] {1, 2}));
        System.out.println(new java.util.ArrayList<String>());
    }
}

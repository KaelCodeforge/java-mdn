// Long 类页的总体示例：装箱拆箱、常量与比较
public class LongJob24Overview {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {

        section("overview-basics");
        Long boxed = 42L;
        long unboxed = boxed;
        System.out.println("自动装箱: " + boxed);
        System.out.println("自动拆箱: " + unboxed);
        System.out.println("Long.MAX_VALUE = " + Long.MAX_VALUE);
        System.out.println("Long.MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("Long.compare(MIN_VALUE, MAX_VALUE) = " + Long.compare(Long.MIN_VALUE, Long.MAX_VALUE));
        System.out.println("0x7fffffffffffffffL == Long.MAX_VALUE: " + (0x7fffffffffffffffL == Long.MAX_VALUE));
    }
}

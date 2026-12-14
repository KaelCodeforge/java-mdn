// Object 的基础契约：构造、equals / hashCode / toString / getClass / clone / finalize
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ObjectBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {

        section("construct");
        Object o = new Object();
        System.out.println("new Object() 拿到的是 Object 的实例：" + (o instanceof Object));
        System.out.println("\"abc\" 也是 Object：" + ("abc" instanceof Object));
        System.out.println("Integer.valueOf(42) 也是 Object：" + (Integer.valueOf(42) instanceof Object));

        section("point");
        final class Point {
            final int x, y;
            Point(int x, int y) { this.x = x; this.y = y; }
            @Override public boolean equals(Object other) {
                if (this == other) return true;
                if (!(other instanceof Point)) return false;
                Point p = (Point) other;
                return x == p.x && y == p.y;
            }
            @Override public int hashCode() { return 31 * x + y; }
            @Override public String toString() { return "Point(" + x + ", " + y + ")"; }
        }
        System.out.println("Point 定义好了，equals / hashCode / toString 三个小节都用它");

        section("equals-default");
        Object a = new Object();
        Object b = new Object();
        System.out.println("两个不同对象 equals -> " + a.equals(b));
        System.out.println("同一个对象 equals 自己 -> " + a.equals(a));
        String s1 = new String("hi");
        String s2 = new String("hi");
        System.out.println("内容相同的两个 String equals -> " + s1.equals(s2)
                + "（String 覆写了 equals，比的是内容）");

        section("equals-contract");
        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 2);
        Point p3 = new Point(1, 3);
        System.out.println("p1.equals(p2) -> " + p1.equals(p2));
        System.out.println("p1.equals(p3) -> " + p1.equals(p3));
        System.out.println("p1.equals(\"不是点\") -> " + p1.equals("不是点"));
        System.out.println("p1.equals(null) -> " + p1.equals(null));

        section("hashcode");
        Point q1 = new Point(1, 2);
        Point q2 = new Point(1, 2);
        System.out.println("Point(1, 2).hashCode() -> " + q1.hashCode() + "（31 * x + y）");
        System.out.println("equals 相等则 hashCode 必须相等：" + (q1.hashCode() == q2.hashCode()));

        final class BadPoint {
            final int x, y;
            BadPoint(int x, int y) { this.x = x; this.y = y; }
            @Override public boolean equals(Object other) {
                if (!(other instanceof BadPoint)) return false;
                BadPoint p = (BadPoint) other;
                return x == p.x && y == p.y;
            }
        }
        BadPoint b1 = new BadPoint(1, 2);
        BadPoint b2 = new BadPoint(1, 2);
        System.out.println("BadPoint 只覆写了 equals：" + b1.equals(b2));
        System.out.println("但两个哈希不相等：" + (b1.hashCode() != b2.hashCode()) + " —— 破坏了这条规矩，不能当 HashMap 的键");

        section("tostring");
        Point t = new Point(3, 4);
        System.out.println(t);
        System.out.println("拼接 \"值是 \" + t -> " + ("值是 " + t));
        Object plain = new Object();
        String s = plain.toString();
        System.out.println("默认 toString 是 类名@十六进制 的形式：" + s.startsWith("java.lang.Object@"));

        section("getclass");
        Object str = "hello";
        Object num = Integer.valueOf(42);
        System.out.println("String 实例的运行时类型：" + str.getClass().getName());
        System.out.println("不带包名：" + str.getClass().getSimpleName());
        System.out.println("Integer 实例的运行时类型：" + num.getClass().getName());
        System.out.println("getClass() 和类字面量是同一个 Class：" + ("x".getClass() == String.class));
        Method gc = String.class.getMethod("getClass");
        System.out.println("getClass() 是 final，覆写不了：" + Modifier.isFinal(gc.getModifiers()));

        section("clone-shallow");
        final class Box implements Cloneable {
            int[] data = { 1, 2, 3 };
            @Override public Box clone() {
                try {
                    return (Box) super.clone();
                } catch (CloneNotSupportedException e) {
                    throw new AssertionError(e);     // 实现了 Cloneable，永远到不了这里
                }
            }
        }
        Box box1 = new Box();
        Box box2 = box1.clone();
        System.out.println("clone 出来的是新对象：" + (box1 != box2));
        System.out.println("但数组字段还是同一个引用：" + (box1.data == box2.data) + "（浅拷贝）");
        box2.data[0] = 99;
        System.out.println("改克隆的数组，原对象也跟着变：" + box1.data[0]);

        section("clone-not-cloneable");
        final class NoClone {
            Object copy() throws CloneNotSupportedException {
                return super.clone();      // Object.clone 是 protected，子类里能调
            }
        }
        boolean threw = false;
        try {
            new NoClone().copy();
        } catch (CloneNotSupportedException e) {
            threw = true;
        }
        System.out.println("没实现 Cloneable，super.clone() 抛 CloneNotSupportedException：" + threw);

        section("finalize-signature");
        Method fin = Object.class.getDeclaredMethod("finalize");
        System.out.println(fin.toGenericString());
        System.out.println("访问级别是 protected：" + Modifier.isProtected(fin.getModifiers()));
    }
}

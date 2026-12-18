// @require-jdk 17

/** Record：record 基类的构造、equals、hashCode、toString 行为 */
public class RecordBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    record Point(int x, int y) {
    }

    record Positive(int value) {
        Positive {
            if (value <= 0) {
                throw new IllegalArgumentException("value 必须为正数: " + value);
            }
        }
    }

    record Normalized(int num, int den) {
        Normalized {
            if (den == 0) {
                throw new IllegalArgumentException("分母不能为 0");
            }
            if (den < 0) {
                num = -num;
                den = -den;
            }
            int a = Math.abs(num);
            int b = den;
            while (b != 0) {
                int t = a % b;
                a = b;
                b = t;
            }
            num /= a;
            den /= a;
        }
    }

    record Box(String label) {
    }

    record Ints(int[] values) {
    }

    public static void main(String[] args) {
        section("class-basics");
        Point p = new Point(3, 4);
        System.out.println("访问器 x(): " + p.x() + "，y(): " + p.y());
        System.out.println("toString(): " + p);
        System.out.println("Record 是所有 record 的父类: " + (p instanceof Record));
        Record base = p;
        System.out.println("通过 Record 引用调用 toString(): " + base.toString());
        System.out.println("Class.isRecord(): " + Point.class.isRecord());

        section("constructor-basic");
        Point origin = new Point(0, 0);
        System.out.println("规范构造器 new Point(0, 0): " + origin);
        System.out.println("隐式构造器初始化全部组件: x=" + origin.x() + ", y=" + origin.y());
        Record ctorBase = origin;
        System.out.println("实例由 Record 基类持有: " + ctorBase);

        section("constructor-validate");
        Positive ok = new Positive(7);
        System.out.println("校验通过: " + ok);
        System.out.println("是 Record 的实例: " + (ok instanceof Record));
        try {
            new Positive(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("校验失败抛出: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        Normalized half = new Normalized(2, -4);
        System.out.println("构造器里规范化组件: " + half + "，equals 对照: " + half.equals(new Normalized(-1, 2)));

        section("equals-basic");
        Point a = new Point(3, 4);
        Point b = new Point(3, 4);
        Point c = new Point(3, 5);
        System.out.println("组件相同: " + a.equals(b));
        System.out.println("组件不同: " + a.equals(c));
        System.out.println("复制构造出的实例与原件相等: " + a.equals(new Point(a.x(), a.y())));
        System.out.println("自身比较: " + a.equals(a));

        section("equals-different-type");
        Point diffP = new Point(1, 1);
        Box box = new Box("x");
        System.out.println("不同 record 类: " + diffP.equals(box));
        System.out.println("与普通字符串: " + diffP.equals("Point[x=1, y=1]"));

        section("equals-null");
        Point nullP = new Point(1, 1);
        System.out.println("equals(null): " + nullP.equals(null));

        section("equals-array-component");
        Ints i1 = new Ints(new int[] {1, 2});
        Ints i2 = new Ints(new int[] {1, 2});
        int[] shared = new int[] {1, 2};
        Ints i3 = new Ints(shared);
        Ints i4 = new Ints(shared);
        System.out.println("两个内容相同但不同的数组: " + i1.equals(i2));
        System.out.println("共享同一个数组引用: " + i3.equals(i4));

        section("hashCode-basic");
        Point ha = new Point(3, 4);
        Point hb = new Point(3, 4);
        Point hc = new Point(4, 3);
        System.out.println("相等实例哈希相同: " + (ha.hashCode() == hb.hashCode()));
        System.out.println("组件相等时对象也可作 Map 键: " + java.util.Objects.equals(ha, hb));
        System.out.println("与自身比较: " + (ha.hashCode() == ha.hashCode()));
        System.out.println("不同组件通常不同哈希: " + (ha.hashCode() != hc.hashCode()));

        section("toString-basic");
        System.out.println("Point: " + new Point(3, 4).toString());
        System.out.println("Box: " + new Box("hello").toString());
        System.out.println("相等的 record 字符串也相等: "
                + new Point(3, 4).toString().equals(new Point(3, 4).toString()));
    }
}

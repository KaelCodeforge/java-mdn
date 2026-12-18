/** Number 的构造器与 6 个原始类型转换方法 */
public class NumberJob080 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 自定义 Number 子类：直接把 int 按各种类型返回 */
    static class Wrapped extends Number {
        private final int value;

        Wrapped(int value) {
            super();
            this.value = value;
        }

        @Override
        public int intValue() {
            return value;
        }

        @Override
        public long longValue() {
            return value;
        }

        @Override
        public float floatValue() {
            return value;
        }

        @Override
        public double doubleValue() {
            return value;
        }
    }

    /** 带小数的 Number 子类：演示 intValue 截断后再由 byteValue / shortValue 收窄 */
    static class Truncating extends Number {
        private final double value;

        Truncating(double value) {
            this.value = value;
        }

        @Override
        public int intValue() {
            return (int) value;
        }

        @Override
        public long longValue() {
            return (long) value;
        }

        @Override
        public float floatValue() {
            return (float) value;
        }

        @Override
        public double doubleValue() {
            return value;
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        Number integer = Integer.valueOf(42);
        System.out.println("Integer 作为 Number: int=" + integer.intValue()
                + ", long=" + integer.longValue()
                + ", float=" + integer.floatValue()
                + ", double=" + integer.doubleValue());
        Number decimal = Double.valueOf(3.75);
        System.out.println("Double 作为 Number: intValue=" + decimal.intValue() + "（截断）");
        Number custom = new Wrapped(7);
        System.out.println("自定义子类: doubleValue=" + custom.doubleValue() + ", byteValue=" + custom.byteValue());

        section("Number-ctor-subclass");
        class Counter extends Number {
            private final int count;

            Counter(int count) {
                super();
                this.count = count;
            }

            @Override
            public int intValue() {
                return count;
            }

            @Override
            public long longValue() {
                return count;
            }

            @Override
            public float floatValue() {
                return count;
            }

            @Override
            public double doubleValue() {
                return count;
            }
        }
        Number counter = new Counter(5);
        System.out.println("子类构造器调用 super() 即 Number(): count = " + counter.intValue());

        section("byteValue-basic");
        Number small = Integer.valueOf(127);
        System.out.println("127.byteValue() = " + small.byteValue());
        System.out.println("Wrapped(200).byteValue() = " + new Wrapped(200).byteValue());
        Truncating t = new Truncating(300.9);
        System.out.println("Truncating(300.9): intValue=" + t.intValue() + ", byteValue=" + t.byteValue());
        System.out.println("Wrapped(-1).byteValue() = " + new Wrapped(-1).byteValue());

        section("doubleValue-basic");
        Number i = Integer.valueOf(42);
        System.out.println("Integer(42).doubleValue() = " + i.doubleValue());
        Number f = Float.valueOf(1.1f);
        System.out.println("Float(1.1f).doubleValue() = " + f.doubleValue());
        Number big = Long.valueOf(9007199254740993L);
        System.out.println("Long(9007199254740993).doubleValue() = " + big.doubleValue());
        System.out.println("Truncating(9.9).doubleValue() = " + new Truncating(9.9).doubleValue());

        section("floatValue-basic");
        Number d = Double.valueOf(3.141592653589793);
        System.out.println("pi.floatValue() = " + d.floatValue());
        Number twoHalf = Double.valueOf(2.5);
        System.out.println("Double(2.5).floatValue() = " + twoHalf.floatValue());
        Number above = Integer.valueOf(16777217);
        System.out.println("Integer(16777217).floatValue() = " + above.floatValue());
        System.out.println("Truncating(1.25).floatValue() = " + new Truncating(1.25).floatValue());

        section("intValue-basic");
        Number whole = Integer.valueOf(42);
        System.out.println("Integer(42).intValue() = " + whole.intValue());
        System.out.println("Double(3.99).intValue() = " + Double.valueOf(3.99).intValue());
        System.out.println("Double(-3.99).intValue() = " + Double.valueOf(-3.99).intValue());
        Number wide = Long.valueOf(4294967297L);
        System.out.println("Long(4294967297).intValue() = " + wide.intValue());
        System.out.println("Double(1e20).intValue() = " + Double.valueOf(1e20).intValue());
        System.out.println("Double(NaN).intValue() = " + Double.valueOf(Double.NaN).intValue());
        System.out.println("Truncating(9.9).intValue() = " + new Truncating(9.9).intValue());

        section("longValue-basic");
        Number i2 = Integer.valueOf(42);
        System.out.println("Integer(42).longValue() = " + i2.longValue());
        System.out.println("Double(3.99).longValue() = " + Double.valueOf(3.99).longValue());
        Number f2 = Float.valueOf(1.5f);
        System.out.println("Float(1.5).longValue() = " + f2.longValue());
        Number max = Long.valueOf(Long.MAX_VALUE);
        System.out.println("Long.MAX_VALUE.longValue() = " + max.longValue());
        System.out.println("Double(1e30).longValue() = " + Double.valueOf(1e30).longValue());
        System.out.println("Truncating(12.9).longValue() = " + new Truncating(12.9).longValue());

        section("shortValue-basic");
        Number s = Short.valueOf((short) 7);
        System.out.println("Short(7).shortValue() = " + s.shortValue());
        System.out.println("Wrapped(300).shortValue() = " + new Wrapped(300).shortValue());
        Truncating st = new Truncating(70000.5);
        System.out.println("Truncating(70000.5): intValue=" + st.intValue() + ", shortValue=" + st.shortValue());
        System.out.println("Wrapped(-1).shortValue() = " + new Wrapped(-1).shortValue());
    }
}

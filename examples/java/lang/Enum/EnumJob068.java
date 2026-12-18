import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

public class EnumJob068 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    enum Color { RED, GREEN, BLUE }

    enum Status {
        TODO {
            public String toString() {
                return "待办";
            }
        },
        DONE {
            public String toString() {
                return "已完成";
            }
        }
    }

    enum Operation {
        PLUS {
            int apply(int a, int b) {
                return a + b;
            }
        },
        MINUS {
            int apply(int a, int b) {
                return a - b;
            }
        };

        abstract int apply(int a, int b);
    }

    enum Planet {
        MERCURY(1), VENUS(2);

        final int order;

        Planet(int order) {
            this.order = order;
        }
    }

    public static void main(String[] args) throws Exception {
        section("Enum-overview");
        System.out.println("values() 按声明顺序 -> " + Arrays.toString(Color.values()));
        System.out.println("name() -> " + Color.GREEN.name() + "，ordinal() -> " + Color.GREEN.ordinal());
        System.out.println("valueOf 找回同一常量 -> " + (Color.valueOf("BLUE") == Color.BLUE));
        System.out.println("Enum.valueOf 也得到同一常量 -> " + (Enum.valueOf(Color.class, "RED") == Color.RED));
        System.out.println("compareTo 按声明顺序 -> " + Color.RED.compareTo(Color.BLUE));
        System.out.println("EnumSet 按声明顺序 -> " + EnumSet.of(Color.BLUE, Color.RED));
        EnumMap<Color, Integer> scores = new EnumMap<Color, Integer>(Color.class);
        scores.put(Color.GREEN, 5);
        scores.put(Color.RED, 7);
        System.out.println("EnumMap 按声明顺序遍历 -> " + scores);

        section("Enum-constructor");
        System.out.println("枚举常量初始化时由编译器调用构造器，name/ordinal 随之确定 -> " + Planet.MERCURY.name() + "#" + Planet.MERCURY.ordinal() + "，自定义字段 order=" + Planet.MERCURY.order);
        Constructor<?> enumCtor = Enum.class.getDeclaredConstructor(String.class, int.class);
        System.out.println("Enum 构造器签名 -> " + enumCtor);
        System.out.println("protected 修饰 -> " + Modifier.isProtected(enumCtor.getModifiers()));
        try {
            enumCtor.newInstance("X", 99);
        } catch (IllegalAccessException e) {
            System.out.println("外部代码直接反射调用 -> IllegalAccessException");
        }

        section("clone-unavailable");
        Method cloneMethod = Enum.class.getDeclaredMethod("clone");
        System.out.println("clone 修饰符 -> " + Modifier.toString(cloneMethod.getModifiers()));
        cloneMethod.setAccessible(true);
        try {
            cloneMethod.invoke(Color.RED);
        } catch (InvocationTargetException e) {
            System.out.println("反射调用 clone 抛出 -> " + e.getCause().getClass().getName());
        }

        section("compareTo-order");
        System.out.println("RED.compareTo(RED) -> " + Color.RED.compareTo(Color.RED));
        System.out.println("RED.compareTo(GREEN) < 0 -> " + (Color.RED.compareTo(Color.GREEN) < 0));
        System.out.println("BLUE.compareTo(RED) > 0 -> " + (Color.BLUE.compareTo(Color.RED) > 0));
        System.out.println("结果等于 ordinal 之差 -> " + (Color.RED.compareTo(Color.BLUE) == Color.RED.ordinal() - Color.BLUE.ordinal()));
        Enum rawRed = Color.RED;
        try {
            rawRed.compareTo(Status.TODO);
        } catch (ClassCastException e) {
            System.out.println("不同枚举类型比较 -> ClassCastException");
        }

        section("equals-identity");
        System.out.println("RED.equals(RED) -> " + Color.RED.equals(Color.RED));
        System.out.println("RED.equals(GREEN) -> " + Color.RED.equals(Color.GREEN));
        System.out.println("RED.equals(\"RED\") -> " + Color.RED.equals("RED"));
        System.out.println("RED.equals(null) -> " + Color.RED.equals(null));
        System.out.println("与 == 等价 -> " + (Color.RED.equals(Color.valueOf("RED")) == (Color.RED == Color.valueOf("RED"))));

        section("finalize-cannot-override");
        Method finalizeMethod = Enum.class.getDeclaredMethod("finalize");
        System.out.println("finalize 修饰符 -> " + Modifier.toString(finalizeMethod.getModifiers()));
        finalizeMethod.setAccessible(true);
        finalizeMethod.invoke(Color.RED);
        System.out.println("反射调用 finalize 什么也不做，正常返回");

        section("getDeclaringClass-constant-body");
        System.out.println("无类体的常量 getClass() == getDeclaringClass() -> " + (Color.RED.getClass() == Color.RED.getDeclaringClass()));
        System.out.println("带类体的常量 getDeclaringClass() == Operation.class -> " + (Operation.PLUS.getDeclaringClass() == Operation.class));
        System.out.println("带类体的常量 getClass() == Operation.class -> " + (Operation.PLUS.getClass() == Operation.class));
        System.out.println("同类型两常量 getDeclaringClass() 相同 -> " + (Operation.PLUS.getDeclaringClass() == Operation.MINUS.getDeclaringClass()));
        System.out.println("声明类简单名 -> " + Operation.PLUS.getDeclaringClass().getSimpleName());

        section("hashCode-stable");
        System.out.println("同一常量 hashCode() 稳定 -> " + (Color.RED.hashCode() == Color.RED.hashCode()));
        System.out.println("equals 相等的常量 hashCode() 相等 -> " + (Color.RED.equals(Color.valueOf("RED")) && Color.RED.hashCode() == Color.valueOf("RED").hashCode()));
        Set<Color> set = new HashSet<Color>();
        set.add(Color.RED);
        set.add(Color.valueOf("RED"));
        System.out.println("放入 HashSet 后去重 -> " + set.size());

        section("name-declared");
        System.out.println("name() 返回声明标识符 -> " + Status.TODO.name());
        System.out.println("重写 toString() 后返回 -> " + Status.TODO.toString());
        System.out.println("重写 toString() 不影响 name() -> " + (Status.TODO.name().equals("TODO")));

        section("ordinal-position");
        System.out.println("RED.ordinal() -> " + Color.RED.ordinal());
        System.out.println("GREEN.ordinal() -> " + Color.GREEN.ordinal());
        System.out.println("BLUE.ordinal() -> " + Color.BLUE.ordinal());

        section("toString-default-and-override");
        System.out.println("默认 toString() 返回 name() -> " + Color.GREEN.toString() + " / " + Color.GREEN.name());
        System.out.println("重写 toString() 后拼接 -> " + ("" + Status.DONE));
        System.out.println("name() 仍是声明名 -> " + Status.DONE.name());

        section("valueOf-basic");
        Color red = Enum.valueOf(Color.class, "RED");
        System.out.println("Enum.valueOf(Color.class, \"RED\") == Color.RED -> " + (red == Color.RED));
        System.out.println("隐式 valueOf(\"GREEN\") == Color.GREEN -> " + (Color.valueOf("GREEN") == Color.GREEN));
        try {
            Enum.valueOf(Color.class, "red");
        } catch (IllegalArgumentException e) {
            System.out.println("大小写不匹配的常量名 -> " + e.getClass().getSimpleName());
        }
        try {
            Enum.valueOf((Class) String.class, "RED");
        } catch (IllegalArgumentException e) {
            System.out.println("非枚举类型 -> " + e.getClass().getSimpleName());
        }
        try {
            Enum.valueOf(Color.class, null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null -> " + e.getClass().getSimpleName());
        }
        try {
            Enum.valueOf((Class) null, "RED");
        } catch (NullPointerException e) {
            System.out.println("enumType 为 null -> " + e.getClass().getSimpleName());
        }
    }
}

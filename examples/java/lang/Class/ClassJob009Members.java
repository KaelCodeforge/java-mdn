import java.lang.reflect.Field;
import java.util.Arrays;

public class ClassJob009Members {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static class Outer {
        public static class PubNested {
        }

        static class PkgNested {
        }

        private static class PrivNested {
        }

        public interface PubInterface {
        }

        private interface PrivInterface {
        }
    }

    public static class OuterSub extends Outer {
    }

    public static class Fields {
        public int x = 1;
        private String secret = "s";
    }

    public static class SubFields extends Fields {
    }

    static String sortedSimpleNames(Class<?>[] classes) {
        String[] names = new String[classes.length];
        for (int i = 0; i < classes.length; i++) {
            names[i] = classes[i].getSimpleName();
        }
        Arrays.sort(names);
        return Arrays.toString(names);
    }

    public static void main(String[] args) throws Exception {
        section("getClasses-basic");
        System.out.println("Outer 的 public 成员类 -> " + sortedSimpleNames(Outer.class.getClasses()));
        System.out.println("OuterSub 继承到的 public 成员类 -> "
                + sortedSimpleNames(OuterSub.class.getClasses()));

        section("getClasses-empty");
        System.out.println("String.class -> " + String.class.getClasses().length);
        System.out.println("int.class -> " + int.class.getClasses().length);
        System.out.println("String[].class -> " + String[].class.getClasses().length);

        section("getDeclaredClasses-basic");
        System.out.println("Outer 声明的全部成员类 -> "
                + sortedSimpleNames(Outer.class.getDeclaredClasses()));
        System.out.println("OuterSub 自己声明的成员类个数 -> "
                + OuterSub.class.getDeclaredClasses().length);
        System.out.println("String.class 声明的成员类个数 -> "
                + String.class.getDeclaredClasses().length);
        System.out.println("int.class 声明的成员类个数 -> " + int.class.getDeclaredClasses().length);
        System.out.println("String[].class 声明的成员类个数 -> "
                + String[].class.getDeclaredClasses().length);

        section("getDeclaredField-basic");
        Field xField = Fields.class.getDeclaredField("x");
        System.out.println("字段名 -> " + xField.getName() + "，类型 -> " + xField.getType().getName());
        Fields fields = new Fields();
        System.out.println("读取 public 字段 x -> " + xField.get(fields));
        Field secretField = Fields.class.getDeclaredField("secret");
        secretField.setAccessible(true);
        System.out.println("读取 private 字段 secret -> " + secretField.get(fields));

        section("getDeclaredField-missing");
        try {
            Fields.class.getDeclaredField("nope");
        } catch (NoSuchFieldException ex) {
            System.out.println("不存在的字段 -> " + ex.getClass().getName());
        }
        try {
            SubFields.class.getDeclaredField("x");
        } catch (NoSuchFieldException ex) {
            System.out.println("继承来的字段不在 getDeclaredField 结果里 -> "
                    + ex.getClass().getName());
        }

        section("getDeclaredField-null");
        try {
            Fields.class.getDeclaredField(null);
        } catch (NullPointerException ex) {
            System.out.println("name 为 null -> " + ex.getClass().getName());
        }

        section("getDeclaredField-array");
        try {
            int[].class.getDeclaredField("length");
        } catch (NoSuchFieldException ex) {
            System.out.println("数组类型的 length 字段找不到 -> " + ex.getClass().getName());
        }
    }
}

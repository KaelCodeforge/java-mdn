import java.lang.reflect.Field;
import java.util.Arrays;

public class ClassFieldReflection {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Base {
        public int basePublic = 1;
        protected int baseProtected = 2;
        int basePackage = 3;
        private int basePrivate = 4;
    }

    interface Config {
        int MAX = 10;
    }

    static class Child extends Base implements Config {
        public static final String CONSTANT = "constant";
        public double ratio = 0.5;
        protected String label = "label";
        boolean flag = true;
        private long secret = 42L;
    }

    static class ChildNoFields extends Base implements Config {}

    public static void main(String[] args) throws Exception {
        section("getDeclaredFields-all");
        Field[] declared = Child.class.getDeclaredFields();
        String[] names = new String[declared.length];
        for (int i = 0; i < declared.length; i++) {
            names[i] = declared[i].getName();
        }
        Arrays.sort(names);
        System.out.println("Child 自己声明的字段（public/protected/包级/private 全含）：" + Arrays.toString(names));
        System.out.println("共 " + declared.length + " 个，不包含从 Base 继承的 basePublic 等字段");

        section("getDeclaredFields-empty");
        System.out.println("只继承、自己不声明字段的类：" + ChildNoFields.class.getDeclaredFields().length + " 个");
        System.out.println("没有字段的接口：" + Runnable.class.getDeclaredFields().length + " 个");
        System.out.println("数组类型：" + int[].class.getDeclaredFields().length + " 个");
        System.out.println("基本类型：" + int.class.getDeclaredFields().length + " 个");

        section("getFields-public");
        Field[] pub = Child.class.getFields();
        String[] pubNames = new String[pub.length];
        for (int i = 0; i < pub.length; i++) {
            pubNames[i] = pub[i].getDeclaringClass().getSimpleName() + "." + pub[i].getName();
        }
        Arrays.sort(pubNames);
        System.out.println("Child 可访问的 public 字段（含继承的与接口常量）：" + Arrays.toString(pubNames));

        section("getFields-edge");
        Field[] inherited = ChildNoFields.class.getFields();
        String[] inheritedNames = new String[inherited.length];
        for (int i = 0; i < inherited.length; i++) {
            inheritedNames[i] = inherited[i].getDeclaringClass().getSimpleName() + "." + inherited[i].getName();
        }
        Arrays.sort(inheritedNames);
        System.out.println("自己没声明字段，只拿到父类与接口的 public 字段：" + Arrays.toString(inheritedNames));
        System.out.println("数组类型：" + int[].class.getFields().length + " 个");
        System.out.println("基本类型：" + int.class.getFields().length + " 个");

        section("getField-basic");
        Field ratio = Child.class.getField("ratio");
        System.out.println("Child.class.getField(\"ratio\") -> " + ratio.getDeclaringClass().getSimpleName() + "." + ratio.getName()
                + "，类型 " + ratio.getType().getSimpleName());
        System.out.println("沿继承链找到父类的 public 字段：" + Child.class.getField("basePublic").getDeclaringClass().getSimpleName());
        System.out.println("沿接口找到常量：" + Child.class.getField("MAX").getDeclaringClass().getSimpleName());
        System.out.println("反射读取字段值：" + Child.class.getField("ratio").getDouble(new Child()));

        section("getField-errors");
        try {
            Child.class.getField("secret");
        } catch (NoSuchFieldException e) {
            System.out.println("private 字段找不到：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getField("label");
        } catch (NoSuchFieldException e) {
            System.out.println("protected 字段也找不到：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            int[].class.getField("length");
        } catch (NoSuchFieldException e) {
            System.out.println("数组的 length 不算字段：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
        }
        try {
            Child.class.getField(null);
        } catch (NullPointerException e) {
            System.out.println("name 为 null：" + e.getClass().getSimpleName());
        }
    }
}

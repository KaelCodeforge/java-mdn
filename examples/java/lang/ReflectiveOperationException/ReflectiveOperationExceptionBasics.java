/**
 * ReflectiveOperationException 类页示例。
 */
public class ReflectiveOperationExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("type-hierarchy");
        ReflectiveOperationException base = new ReflectiveOperationException("反射失败");
        System.out.println("是 Exception   -> " + (base instanceof Exception));
        System.out.println("是 Throwable   -> " + (base instanceof Throwable));
        System.out.println("是 RuntimeException -> " + ((Object) base instanceof RuntimeException));

        section("subclasses");
        Class<?>[] types = {
            ClassNotFoundException.class,
            IllegalAccessException.class,
            InstantiationException.class,
            NoSuchFieldException.class,
            NoSuchMethodException.class
        };
        for (Class<?> type : types) {
            System.out.println(type.getSimpleName() + " 是 ReflectiveOperationException 子类 -> "
                    + ReflectiveOperationException.class.isAssignableFrom(type));
        }

        section("catch-class-not-found");
        try {
            Class.forName("com.example.NotExist");
        } catch (ReflectiveOperationException e) {
            System.out.println("Class.forName 失败 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("catch-no-such-method");
        try {
            String.class.getMethod("noSuchMethod");
        } catch (ReflectiveOperationException e) {
            System.out.println("getMethod 失败 -> " + e.getClass().getSimpleName());
        }

        section("catch-no-such-field");
        try {
            String.class.getField("noSuchField");
        } catch (ReflectiveOperationException e) {
            System.out.println("getField 失败 -> " + e.getClass().getSimpleName());
        }

        section("catch-illegal-access");
        try {
            HiddenCtor.class.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            System.out.println("访问私有构造器 -> " + e.getClass().getSimpleName());
        }

        section("catch-instantiation");
        try {
            java.io.InputStream.class.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            System.out.println("实例化抽象类 -> " + e.getClass().getSimpleName());
        }

        section("single-catch-for-all");
        String[] labels = {"类不存在", "方法不存在", "字段不存在"};
        for (int i = 0; i < labels.length; i++) {
            try {
                if (i == 0) {
                    Class.forName("com.example.NotExist");
                } else if (i == 1) {
                    String.class.getMethod("noSuchMethod");
                } else {
                    String.class.getField("noSuchField");
                }
            } catch (ReflectiveOperationException e) {
                System.out.println(labels[i] + " -> " + e.getClass().getSimpleName());
            }
        }
    }
}

class HiddenCtor {
    private HiddenCtor() {
    }
}

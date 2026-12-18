import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class ClassJob009Constructors {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static class Sample {
        public Sample() {
        }

        public Sample(int value) {
        }

        protected Sample(String text, int value) {
        }

        private Sample(String text) {
        }
    }

    static String describe(Constructor<?> constructor) {
        Class<?>[] params = constructor.getParameterTypes();
        StringBuilder sb = new StringBuilder();
        sb.append(Modifier.toString(constructor.getModifiers()));
        sb.append(" params=").append(params.length);
        for (Class<?> param : params) {
            sb.append(' ').append(param.getSimpleName());
        }
        return sb.toString();
    }

    public static void main(String[] args) throws Exception {
        section("getConstructor-basic");
        Constructor<Sample> noArg = Sample.class.getConstructor();
        System.out.println("无参 public 构造器 -> params=" + noArg.getParameterTypes().length);
        Constructor<Sample> intCtor = Sample.class.getConstructor(int.class);
        System.out.println("getConstructor(int.class) -> params="
                + intCtor.getParameterTypes().length + "，类型 "
                + intCtor.getParameterTypes()[0].getName());
        System.out.println("声明类 -> " + intCtor.getDeclaringClass().getSimpleName());

        section("getConstructor-missing");
        try {
            Sample.class.getConstructor(String.class);
        } catch (NoSuchMethodException ex) {
            System.out.println("private 构造器不在 getConstructor 结果里 -> "
                    + ex.getClass().getName());
        }
        try {
            Sample.class.getConstructor(double.class);
        } catch (NoSuchMethodException ex) {
            System.out.println("不存在的签名 -> " + ex.getClass().getName());
        }

        section("getConstructors-basic");
        Constructor<?>[] publicCtors = Sample.class.getConstructors();
        System.out.println("public 构造器个数 -> " + publicCtors.length);
        String[] descriptions = new String[publicCtors.length];
        for (int i = 0; i < publicCtors.length; i++) {
            descriptions[i] = describe(publicCtors[i]);
        }
        Arrays.sort(descriptions);
        System.out.println("public 构造器列表 -> " + Arrays.toString(descriptions));
        System.out.println("int.class 的 public 构造器个数 -> " + int.class.getConstructors().length);
        System.out.println("String[] 的 public 构造器个数 -> " + String[].class.getConstructors().length);

        section("getDeclaredConstructor-basic");
        Constructor<Sample> stringCtor = Sample.class.getDeclaredConstructor(String.class);
        System.out.println("getDeclaredConstructor(String.class) -> " + describe(stringCtor));
        stringCtor.setAccessible(true);
        Sample created = stringCtor.newInstance("hello");
        System.out.println("通过 private 构造器创建实例 -> " + (created instanceof Sample));
        Constructor<Sample> twoArgs = Sample.class.getDeclaredConstructor(String.class, int.class);
        System.out.println("protected (String, int) -> " + describe(twoArgs));

        section("getDeclaredConstructor-missing");
        try {
            Sample.class.getDeclaredConstructor(double.class);
        } catch (NoSuchMethodException ex) {
            System.out.println("不存在的签名 -> " + ex.getClass().getName());
        }

        section("getDeclaredConstructors-basic");
        Constructor<?>[] declared = Sample.class.getDeclaredConstructors();
        System.out.println("全部声明的构造器个数 -> " + declared.length);
        String[] declaredDescriptions = new String[declared.length];
        for (int i = 0; i < declared.length; i++) {
            declaredDescriptions[i] = describe(declared[i]);
        }
        Arrays.sort(declaredDescriptions);
        System.out.println("全部声明的构造器 -> " + Arrays.toString(declaredDescriptions));
        System.out.println("接口的构造器个数 -> " + Runnable.class.getDeclaredConstructors().length);
        System.out.println("int.class 的构造器个数 -> " + int.class.getDeclaredConstructors().length);
    }
}

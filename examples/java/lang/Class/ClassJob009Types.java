import java.util.ArrayList;
import java.util.List;

public class ClassJob009Types {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Animal {
    }

    static class Dog extends Animal {
    }

    static class Cat extends Animal {
    }

    public static void main(String[] args) throws Exception {
        section("asSubclass-ok");
        Class<?> animalClass = Dog.class;
        Class<? extends Animal> narrowed = animalClass.asSubclass(Animal.class);
        System.out.println("narrowed.getName() -> " + narrowed.getName());
        System.out.println("成功后返回同一个 Class 对象 -> " + (narrowed == animalClass));
        Class<? extends Dog> itself = Dog.class.asSubclass(Dog.class);
        System.out.println("类本身也算自己的子类型 -> " + (itself == Dog.class));

        section("asSubclass-fail");
        try {
            Animal.class.asSubclass(Dog.class);
        } catch (ClassCastException ex) {
            System.out.println("Animal.class.asSubclass(Dog.class) -> " + ex.getClass().getName());
        }

        section("cast-ok");
        Class<String> stringClass = String.class;
        Object raw = "hello";
        String casted = stringClass.cast(raw);
        System.out.println("cast 结果 -> " + casted);
        System.out.println("返回原对象本身 -> " + (casted == raw));

        section("cast-null");
        String nothing = stringClass.cast(null);
        System.out.println("cast(null) -> " + nothing);

        section("cast-fail");
        Class<Integer> intClass = Integer.class;
        try {
            intClass.cast("hello");
        } catch (ClassCastException ex) {
            System.out.println("Integer.class.cast(\"hello\") -> " + ex.getClass().getName());
        }

        section("desiredAssertionStatus-basic");
        System.out.println("本类的断言状态 -> " + ClassJob009Types.class.desiredAssertionStatus());
        System.out.println("String 的断言状态 -> " + String.class.desiredAssertionStatus());

        section("forName-basic");
        Class<?> threadClass = Class.forName("java.lang.Thread");
        System.out.println("forName(\"java.lang.Thread\") == Thread.class -> " + (threadClass == Thread.class));
        System.out.println("getName() -> " + threadClass.getName());
        Class<?> arrayClass = Class.forName("[Ljava.lang.String;");
        System.out.println("数组类 getCanonicalName() -> " + arrayClass.getCanonicalName());

        section("forName-missing");
        try {
            Class.forName("no.such.ClassName");
        } catch (ClassNotFoundException ex) {
            System.out.println("forName(\"no.such.ClassName\") -> " + ex.getClass().getName());
        }

        section("forName-init");
        Class<?> noInit = Class.forName("java.lang.String", false, null);
        System.out.println("initialize=false, loader=null -> " + noInit.getName());
        System.out.println("与 String.class 相同 -> " + (noInit == String.class));
        Class<?> viaAppLoader = Class.forName("java.lang.String", false,
                ClassJob009Types.class.getClassLoader());
        System.out.println("指定应用类加载器也能找到 -> " + (viaAppLoader == String.class));

        section("getCanonicalName-basic");
        System.out.println("String.class -> " + String.class.getCanonicalName());
        System.out.println("int[].class -> " + int[].class.getCanonicalName());
        System.out.println("String[].class -> " + String[].class.getCanonicalName());
        System.out.println("Dog.class -> " + Dog.class.getCanonicalName());

        section("getCanonicalName-null");
        Object anonymous = new Object() {
        };
        System.out.println("匿名类 -> " + anonymous.getClass().getCanonicalName());
        class Local {
        }
        System.out.println("局部类 -> " + Local.class.getCanonicalName());

        section("getClassLoader-basic");
        ClassLoader appLoader = ClassJob009Types.class.getClassLoader();
        System.out.println("应用类有非 null 的类加载器 -> " + (appLoader != null));
        System.out.println("String 由启动类加载器加载 -> " + (String.class.getClassLoader() == null));
        System.out.println("String[] 的类加载器同样为 null -> " + (String[].class.getClassLoader() == null));

        section("getClassLoader-primitive");
        System.out.println("int.class.getClassLoader() -> " + int.class.getClassLoader());
        System.out.println("void.class.getClassLoader() -> " + void.class.getClassLoader());

        section("getComponentType-basic");
        System.out.println("int[].class 的组件类型 -> " + int[].class.getComponentType().getName());
        System.out.println("String[][].class 的组件类型 -> "
                + String[][].class.getComponentType().getName());
        System.out.println("组件类型就是 String[].class -> "
                + (String[][].class.getComponentType() == String[].class));
        System.out.println("String.class 的组件类型 -> " + String.class.getComponentType());
        System.out.println("int.class 的组件类型 -> " + int.class.getComponentType());
        List<String> list = new ArrayList<String>();
        System.out.println("列表实例的类没有组件类型 -> " + list.getClass().getComponentType());
    }
}

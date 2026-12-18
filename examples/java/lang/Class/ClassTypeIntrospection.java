import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ClassTypeIntrospection {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static final class PublicNested {}
    private static class PrivateNested {}
    class Inner {}

    static abstract class AbstractShape {}
    interface Marker {}

    interface FloorWax {}
    interface DessertTopping {}
    static class Shimmer implements FloorWax, DessertTopping {}
    static class Swirl implements DessertTopping, FloorWax {}
    interface SweetCombo extends Comparable<SweetCombo>, Runnable {}

    static class StringArrayList extends ArrayList<String> {}
    static abstract class StringList implements List<String> {}

    static enum Color { RED, GREEN, BLUE }
    static enum UnaryOp {
        NEGATE {
            public int apply(int v) { return -v; }
        };
        public abstract int apply(int v);
    }

    static Class<?> localInMethod;
    static Class<?> anonymousInMethod;
    static Class<?> localInConstructor;

    ClassTypeIntrospection() {
        class LocalInCtor {}
        localInConstructor = LocalInCtor.class;
    }

    void enclosingHolder() {
        class LocalInMethod {}
        localInMethod = LocalInMethod.class;
        anonymousInMethod = new Runnable() {
            @Override
            public void run() {}
        }.getClass();
    }

    public static void main(String[] args) throws Exception {
        section("getName-basic");
        System.out.println("String.class：" + String.class.getName());
        System.out.println("基本类型与 void：" + int.class.getName() + ", " + byte.class.getName()
                + ", " + boolean.class.getName() + ", " + void.class.getName());
        System.out.println("一维 int 数组：" + int[].class.getName());
        System.out.println("一维 String 数组：" + String[].class.getName());
        System.out.println("七维 int 数组：" + new int[1][1][1][1][1][1][1].getClass().getName());

        section("getName-nested");
        System.out.println("成员类用 $ 分隔：" + PublicNested.class.getName());
        System.out.println("getName 与 Class.forName 互逆（数组）：" + (Class.forName(String[].class.getName()) == String[].class));
        System.out.println("getName 与 Class.forName 互逆（嵌套类）：" + (Class.forName(PublicNested.class.getName()) == PublicNested.class));

        section("getModifiers-class");
        System.out.println("String：" + Modifier.toString(String.class.getModifiers()));
        System.out.println("PublicNested：" + Modifier.toString(PublicNested.class.getModifiers()));
        System.out.println("PrivateNested：" + Modifier.toString(PrivateNested.class.getModifiers()));
        System.out.println("AbstractShape：" + Modifier.toString(AbstractShape.class.getModifiers()));
        System.out.println("Marker 接口：" + Modifier.toString(Marker.class.getModifiers()));

        section("getModifiers-primitive-array");
        int intMods = int.class.getModifiers();
        System.out.println("int：" + Modifier.toString(intMods) + "（public=" + Modifier.isPublic(intMods)
                + ", final=" + Modifier.isFinal(intMods) + ", abstract=" + Modifier.isAbstract(intMods)
                + ", interface=" + Modifier.isInterface(intMods) + "）");
        int arrayMods = int[].class.getModifiers();
        System.out.println("int[]：" + Modifier.toString(arrayMods) + "（public=" + Modifier.isPublic(arrayMods)
                + ", final=" + Modifier.isFinal(arrayMods) + ", abstract=" + Modifier.isAbstract(arrayMods)
                + ", interface=" + Modifier.isInterface(arrayMods) + "）");

        section("getDeclaringClass-member");
        new ClassTypeIntrospection().enclosingHolder();
        System.out.println("PublicNested 声明在：" + PublicNested.class.getDeclaringClass().getSimpleName());
        System.out.println("Inner 声明在：" + Inner.class.getDeclaringClass().getSimpleName());
        System.out.println("顶层类返回 null：" + ClassTypeIntrospection.class.getDeclaringClass());
        System.out.println("方法里的局部类不是成员，返回 null：" + localInMethod.getDeclaringClass());
        System.out.println("匿名类不是成员，返回 null：" + anonymousInMethod.getDeclaringClass());
        System.out.println("数组类型返回 null：" + int[].class.getDeclaringClass());
        System.out.println("基本类型返回 null：" + int.class.getDeclaringClass());
        System.out.println("void 返回 null：" + void.class.getDeclaringClass());

        section("getEnclosingClass");
        new ClassTypeIntrospection().enclosingHolder();
        System.out.println("成员类 PublicNested 的外围类：" + PublicNested.class.getEnclosingClass().getSimpleName());
        System.out.println("成员类 Inner 的外围类：" + Inner.class.getEnclosingClass().getSimpleName());
        System.out.println("方法里的局部类，外围类仍是它所在的方法的类：" + localInMethod.getEnclosingClass().getSimpleName());
        System.out.println("方法里的匿名类同理：" + anonymousInMethod.getEnclosingClass().getSimpleName());
        System.out.println("顶层类没有外围类：" + ClassTypeIntrospection.class.getEnclosingClass());
        System.out.println("基本类型没有外围类：" + int.class.getEnclosingClass());

        section("getEnclosingMethod");
        new ClassTypeIntrospection();
        new ClassTypeIntrospection().enclosingHolder();
        Method enclosing = localInMethod.getEnclosingMethod();
        System.out.println("方法里的局部类，外围方法是：" + enclosing.getDeclaringClass().getSimpleName() + "." + enclosing.getName());
        System.out.println("方法里的匿名类，外围方法同样是：" + anonymousInMethod.getEnclosingMethod().getName());
        System.out.println("成员类没有外围方法：" + PublicNested.class.getEnclosingMethod());
        System.out.println("顶层类没有外围方法：" + ClassTypeIntrospection.class.getEnclosingMethod());
        System.out.println("构造器里的局部类不算在方法里：" + localInConstructor.getEnclosingMethod());

        section("getEnclosingConstructor");
        new ClassTypeIntrospection();
        Constructor<?> ctor = localInConstructor.getEnclosingConstructor();
        System.out.println("构造器里的局部类，外围构造器属于：" + ctor.getDeclaringClass().getSimpleName());
        new ClassTypeIntrospection().enclosingHolder();
        System.out.println("方法里的局部类没有外围构造器：" + localInMethod.getEnclosingConstructor());
        System.out.println("成员类返回：" + PublicNested.class.getEnclosingConstructor());
        System.out.println("顶层类返回：" + ClassTypeIntrospection.class.getEnclosingConstructor());

        section("getEnumConstants-enum");
        System.out.println("Color 的常量按声明顺序：" + Arrays.toString(Color.class.getEnumConstants()));
        System.out.println("返回的是 Color[]：" + (Color.class.getEnumConstants() instanceof Color[]));
        System.out.println("每次返回独立的新数组：" + (Color.class.getEnumConstants() != Color.class.getEnumConstants()));

        section("getEnumConstants-non-enum");
        System.out.println("普通类返回：" + String.class.getEnumConstants());
        System.out.println("基本类型返回：" + int.class.getEnumConstants());
        System.out.println("接口返回：" + Runnable.class.getEnumConstants());
        System.out.println("带类体的枚举常量，其匿名子类不是枚举类型，返回：" + UnaryOp.NEGATE.getClass().getEnumConstants());
        System.out.println("而枚举类型本身返回：" + Arrays.toString(UnaryOp.class.getEnumConstants()));

        section("getInterfaces-class");
        Class<?>[] shimmer = Shimmer.class.getInterfaces();
        System.out.println("按 implements 子句的顺序返回：" + shimmer[0].getSimpleName() + ", " + shimmer[1].getSimpleName());
        Class<?>[] swirl = Swirl.class.getInterfaces();
        System.out.println("换个声明顺序结果跟着换：" + swirl[0].getSimpleName() + ", " + swirl[1].getSimpleName());

        section("getInterfaces-interface-array");
        Class<?>[] combo = SweetCombo.class.getInterfaces();
        System.out.println("接口的 extends 列表：" + combo[0].getSimpleName() + ", " + combo[1].getSimpleName());
        System.out.println("没有父接口的接口：" + Marker.class.getInterfaces().length + " 个");
        System.out.println("没有实现接口的类：" + Object.class.getInterfaces().length + " 个");
        System.out.println("基本类型：" + int.class.getInterfaces().length + " 个");
        Class<?>[] arrayInterfaces = String[].class.getInterfaces();
        System.out.println("数组类型固定返回：" + arrayInterfaces[0].getSimpleName() + ", " + arrayInterfaces[1].getSimpleName());

        section("getGenericInterfaces-parameterized");
        Type[] generic = StringList.class.getGenericInterfaces();
        System.out.println("StringList 的泛型接口：" + generic[0]);
        System.out.println("是 ParameterizedType：" + (generic[0] instanceof ParameterizedType));

        section("getGenericInterfaces-plain-and-edge");
        Type[] shimmerTypes = Shimmer.class.getGenericInterfaces();
        System.out.println("非泛型接口返回的是 Class 对象本身：" + (shimmerTypes[0] == FloorWax.class)
                + "，顺序同 getInterfaces：" + (shimmerTypes[1] == DessertTopping.class));
        Type[] arrayTypes = String[].class.getGenericInterfaces();
        System.out.println("数组类型返回：" + arrayTypes[0] + ", " + arrayTypes[1]);
        System.out.println("基本类型返回空数组：" + (int.class.getGenericInterfaces().length == 0));

        section("getGenericSuperclass-parameterized");
        Type superType = StringArrayList.class.getGenericSuperclass();
        System.out.println("StringArrayList 的泛型父类：" + superType);
        System.out.println("是 ParameterizedType：" + (superType instanceof ParameterizedType));
        System.out.println("原始类型：" + ((ParameterizedType) superType).getRawType());

        section("getGenericSuperclass-plain-and-edge");
        Type plain = PublicNested.class.getGenericSuperclass();
        System.out.println("普通继承返回 Class 对象：" + (plain == Object.class) + " -> " + plain);
        System.out.println("Object 本身返回：" + Object.class.getGenericSuperclass());
        System.out.println("接口返回：" + Runnable.class.getGenericSuperclass());
        System.out.println("基本类型返回：" + int.class.getGenericSuperclass());
        System.out.println("数组类型返回 Object 的 Class：" + (String[].class.getGenericSuperclass() == Object.class));
    }
}

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class ClassMembers011 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @Retention(RetentionPolicy.RUNTIME)
    @interface Marker {}

    @Marker
    public static class AnnotatedBase {}

    public static class SubAnnotated extends AnnotatedBase {}

    public interface Greeter {}

    public enum Color { RED, GREEN }

    public static class Nested {}

    public static class Box<T> {}

    public static class Plain {
        public Plain() {}
    }

    public static class NoDefault {
        public NoDefault(int x) {}
    }

    private static class PrivateCtor {
        private PrivateCtor() {}
    }

    public abstract static class AbstractThing {}

    static class LocalHolder {
        Object makeLocal() {
            class Local {}
            return new Local();
        }
    }

    public static void main(String[] args) {
        section("getSimpleName-basic");
        System.out.println("String.class -> [" + String.class.getSimpleName() + "]");
        System.out.println("Nested.class -> [" + Nested.class.getSimpleName() + "]");
        System.out.println("Local.class  -> [" + new LocalHolder().makeLocal().getClass().getSimpleName() + "]");

        section("getSimpleName-array-and-anonymous");
        System.out.println("String[].class -> [" + String[].class.getSimpleName() + "]");
        System.out.println("int[][].class  -> [" + int[][].class.getSimpleName() + "]");
        Object anonymous = new Object() {};
        System.out.println("匿名类 -> [" + anonymous.getClass().getSimpleName() + "]");
        Object arrayOfAnonymous = java.lang.reflect.Array.newInstance(anonymous.getClass(), 1);
        System.out.println("匿名类数组 -> [" + arrayOfAnonymous.getClass().getSimpleName() + "]");

        section("getSuperclass-basic");
        System.out.println("ArrayList -> " + java.util.ArrayList.class.getSuperclass());
        System.out.println("Nested -> " + Nested.class.getSuperclass());

        section("getSuperclass-null-cases");
        System.out.println("Object -> " + Object.class.getSuperclass());
        System.out.println("Runnable -> " + Runnable.class.getSuperclass());
        System.out.println("int -> " + int.class.getSuperclass());
        System.out.println("void -> " + void.class.getSuperclass());

        section("getSuperclass-array");
        System.out.println("String[] -> " + String[].class.getSuperclass());
        System.out.println("int[] -> " + int[].class.getSuperclass());

        section("getTypeName-basic");
        System.out.println("String -> " + String.class.getTypeName());
        System.out.println("int -> " + int.class.getTypeName());
        System.out.println("void -> " + void.class.getTypeName());

        section("getTypeName-array");
        System.out.println("String[] -> " + String[].class.getTypeName());
        System.out.println("int[][] -> " + int[][].class.getTypeName());
        System.out.println("匿名类 -> " + anonymous.getClass().getTypeName());

        section("getTypeParameters-generic");
        java.lang.reflect.TypeVariable<Class<Box>>[] boxParams = Box.class.getTypeParameters();
        System.out.println("Box 类型参数个数: " + boxParams.length + "，名字: " + boxParams[0].getName());
        java.lang.reflect.TypeVariable<Class<java.util.List>>[] listParams = java.util.List.class.getTypeParameters();
        System.out.println("List 类型参数个数: " + listParams.length + "，名字: " + listParams[0].getName());

        section("getTypeParameters-non-generic");
        System.out.println("String 类型参数个数: " + String.class.getTypeParameters().length);
        System.out.println("int 类型参数个数: " + int.class.getTypeParameters().length);

        section("isAnnotation-basic");
        System.out.println("Marker.isAnnotation() -> " + Marker.class.isAnnotation());
        System.out.println("Marker.isInterface() -> " + Marker.class.isInterface());
        System.out.println("Runnable.isAnnotation() -> " + Runnable.class.isAnnotation());
        System.out.println("String.isAnnotation() -> " + String.class.isAnnotation());

        section("isAnnotationPresent-basic");
        System.out.println("AnnotatedBase 上有 Marker: " + AnnotatedBase.class.isAnnotationPresent(Marker.class));
        System.out.println("SubAnnotated 上继承到 Marker: " + SubAnnotated.class.isAnnotationPresent(Marker.class));
        System.out.println("String 上有 Marker: " + String.class.isAnnotationPresent(Marker.class));

        section("isAnnotationPresent-null");
        try {
            AnnotatedBase.class.isAnnotationPresent(null);
        } catch (NullPointerException e) {
            System.out.println("传 null 抛: " + e.getClass().getSimpleName());
        }

        section("isAnonymousClass-basic");
        System.out.println("匿名对象: " + anonymous.getClass().isAnonymousClass());
        System.out.println("Nested: " + Nested.class.isAnonymousClass());
        System.out.println("局部类: " + new LocalHolder().makeLocal().getClass().isAnonymousClass());

        section("isArray-basic");
        System.out.println("String[].class.isArray() -> " + String[].class.isArray());
        System.out.println("int[][].class.isArray() -> " + int[][].class.isArray());
        System.out.println("String.class.isArray() -> " + String.class.isArray());
        System.out.println("int.class.isArray() -> " + int.class.isArray());

        section("isAssignableFrom-basic");
        System.out.println("Number <- Integer: " + Number.class.isAssignableFrom(Integer.class));
        System.out.println("Integer <- Number: " + Integer.class.isAssignableFrom(Number.class));
        System.out.println("Object <- String: " + Object.class.isAssignableFrom(String.class));
        System.out.println("String <- Object: " + String.class.isAssignableFrom(Object.class));
        System.out.println("Runnable <- ArrayList: " + Runnable.class.isAssignableFrom(java.util.ArrayList.class));

        section("isAssignableFrom-primitive-and-null");
        System.out.println("int <- int: " + int.class.isAssignableFrom(int.class));
        System.out.println("int <- long: " + int.class.isAssignableFrom(long.class));
        System.out.println("Integer <- int: " + Integer.class.isAssignableFrom(int.class));
        try {
            Number.class.isAssignableFrom(null);
        } catch (NullPointerException e) {
            System.out.println("传 null 抛: " + e.getClass().getSimpleName());
        }

        section("isEnum-basic");
        System.out.println("Color.isEnum() -> " + Color.class.isEnum());
        System.out.println("Color.RED.getDeclaringClass().isEnum() -> " + Color.RED.getDeclaringClass().isEnum());
        System.out.println("Enum.isEnum() -> " + Enum.class.isEnum());
        System.out.println("String.isEnum() -> " + String.class.isEnum());

        section("isInstance-basic");
        Object text = "abc";
        System.out.println("String.class.isInstance(\"abc\") -> " + String.class.isInstance(text));
        System.out.println("Object.class.isInstance(\"abc\") -> " + Object.class.isInstance(text));
        System.out.println("Integer.class.isInstance(\"abc\") -> " + Integer.class.isInstance(text));
        System.out.println("String.class.isInstance(null) -> " + String.class.isInstance(null));
        System.out.println("CharSequence.class.isInstance(\"abc\") -> " + CharSequence.class.isInstance(text));
        System.out.println("String[].class.isInstance(new String[0]) -> " + String[].class.isInstance(new String[0]));
        System.out.println("int.class.isInstance(Integer.valueOf(1)) -> " + int.class.isInstance(Integer.valueOf(1)));

        section("isInterface-basic");
        System.out.println("Runnable.isInterface() -> " + Runnable.class.isInterface());
        System.out.println("Marker.isInterface() -> " + Marker.class.isInterface());
        System.out.println("String.isInterface() -> " + String.class.isInterface());
        System.out.println("Color.isInterface() -> " + Color.class.isInterface());
        System.out.println("int.isInterface() -> " + int.class.isInterface());

        section("isLocalClass-basic");
        Object local = new LocalHolder().makeLocal();
        System.out.println("方法内定义的类: " + local.getClass().isLocalClass());
        System.out.println("Nested: " + Nested.class.isLocalClass());
        System.out.println("匿名类: " + anonymous.getClass().isLocalClass());

        section("isMemberClass-basic");
        System.out.println("Nested: " + Nested.class.isMemberClass());
        System.out.println("局部类: " + local.getClass().isMemberClass());
        System.out.println("匿名类: " + anonymous.getClass().isMemberClass());
        System.out.println("顶层类 ClassMembers011: " + ClassMembers011.class.isMemberClass());

        section("isPrimitive-basic");
        System.out.println("int.isPrimitive() -> " + int.class.isPrimitive());
        System.out.println("void.isPrimitive() -> " + void.class.isPrimitive());
        System.out.println("boolean.isPrimitive() -> " + boolean.class.isPrimitive());
        System.out.println("Integer.isPrimitive() -> " + Integer.class.isPrimitive());
        System.out.println("int[].isPrimitive() -> " + int[].class.isPrimitive());

        section("isSynthetic-basic");
        System.out.println("String.isSynthetic() -> " + String.class.isSynthetic());
        System.out.println("Nested.isSynthetic() -> " + Nested.class.isSynthetic());
        System.out.println("匿名类.isSynthetic() -> " + anonymous.getClass().isSynthetic());
        System.out.println("String[].isSynthetic() -> " + String[].class.isSynthetic());

        section("newInstance-basic");
        try {
            Plain p = Plain.class.newInstance();
            System.out.println("创建成功: " + p.getClass().getSimpleName());
        } catch (Exception e) {
            System.out.println("意外异常: " + e);
        }

        section("newInstance-failures");
        try {
            AbstractThing.class.newInstance();
        } catch (Exception e) {
            System.out.println("抽象类: " + e.getClass().getSimpleName());
        }
        try {
            NoDefault.class.newInstance();
        } catch (Exception e) {
            System.out.println("无无参构造器: " + e.getClass().getSimpleName());
        }
        try {
            PrivateCtor.class.newInstance();
        } catch (Exception e) {
            System.out.println("私有构造器: " + e.getClass().getSimpleName());
        }
        try {
            Greeter.class.newInstance();
        } catch (Exception e) {
            System.out.println("接口: " + e.getClass().getSimpleName());
        }
        try {
            int.class.newInstance();
        } catch (Exception e) {
            System.out.println("基本类型: " + e.getClass().getSimpleName());
        }

        section("toGenericString-basic");
        System.out.println("Box -> " + Box.class.toGenericString());
        System.out.println("String -> " + String.class.toGenericString());
        System.out.println("Runnable -> " + Runnable.class.toGenericString());
        System.out.println("int -> " + int.class.toGenericString());

        section("toString-basic");
        System.out.println("String -> " + String.class.toString());
        System.out.println("Runnable -> " + Runnable.class.toString());
        System.out.println("Marker -> " + Marker.class.toString());
        System.out.println("int -> " + int.class.toString());
        System.out.println("void -> " + void.class.toString());
        System.out.println("String[] -> " + String[].class.toString());
    }
}

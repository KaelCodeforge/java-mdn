/**
 * InstantiationException：反射实例化失败的示例。
 */
public class InstantiationExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static abstract class Shape {
        abstract double area();
    }

    static class NoNullary {
        NoNullary(int size) {
        }
    }

    public static void main(String[] args) {
        section("abstract-class");
        try {
            Shape.class.newInstance();
        } catch (InstantiationException e) {
            System.out.println("抽象类 newInstance -> " + e.getClass().getName());
            System.out.println("是 ReflectiveOperationException -> " + (e instanceof ReflectiveOperationException));
        } catch (IllegalAccessException e) {
            System.out.println("IllegalAccessException -> " + e.getMessage());
        }

        section("interface");
        try {
            Runnable.class.newInstance();
        } catch (InstantiationException e) {
            System.out.println("接口 newInstance -> " + e.getClass().getSimpleName());
        } catch (IllegalAccessException e) {
            System.out.println("IllegalAccessException -> " + e.getMessage());
        }

        section("no-nullary-constructor");
        try {
            NoNullary.class.newInstance();
        } catch (InstantiationException e) {
            System.out.println("没有无参构造器 -> " + e.getClass().getSimpleName());
        } catch (IllegalAccessException e) {
            System.out.println("IllegalAccessException -> " + e.getMessage());
        }

        section("array-class");
        try {
            int[].class.newInstance();
        } catch (InstantiationException e) {
            System.out.println("数组类型 newInstance -> " + e.getClass().getSimpleName());
        } catch (IllegalAccessException e) {
            System.out.println("IllegalAccessException -> " + e.getMessage());
        }
    }
}

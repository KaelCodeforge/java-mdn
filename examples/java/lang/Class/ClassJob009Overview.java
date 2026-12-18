import java.lang.annotation.Annotation;

public class ClassJob009Overview {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Point {
        int x;
    }

    public static void main(String[] args) throws Exception {
        section("class-object-sources");
        Point point = new Point();
        System.out.println("getClass() 得到运行时类 -> " + point.getClass().getName());
        System.out.println("类字面量 Point.class 是同一个对象 -> " + (Point.class == point.getClass()));
        System.out.println("Class.forName 按全限定名取 -> " + Class.forName("java.lang.String").getName());
        System.out.println("数组共享同一个 Class 对象 -> "
                + (new int[1].getClass() == new int[5].getClass()));
        System.out.println("基本类型也有 Class 对象 -> " + int.class.getName());

        section("class-object-reflection");
        System.out.println("String 的父类 -> " + String.class.getSuperclass().getName());
        System.out.println("Point 声明的字段数 -> " + Point.class.getDeclaredFields().length);
        System.out.println("Class 自身是 final 且有类型参数 -> "
                + (Class.class.getTypeParameters().length == 1)
                + "，类名 " + Class.class.getName());
        Annotation[] annotations = ClassJob009Overview.class.getAnnotations();
        System.out.println("本类声明注解数 -> " + annotations.length);
    }
}

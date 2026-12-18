import java.lang.TypeNotPresentException;

/** TypeNotPresentException 的成员示例：类用法、构造器与 typeName */
public class TypeNotPresentExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("TypeNotPresentException-class");
        TypeNotPresentException ex = new TypeNotPresentException(
                "com.example.MissingType", new ClassNotFoundException("com.example.MissingType"));
        System.out.println("异常类型: " + ex.getClass().getName());
        System.out.println("是 RuntimeException（非受检）: " + (ex instanceof RuntimeException));
        System.out.println("消息: " + ex.getMessage());
        System.out.println("typeName(): " + ex.typeName());
        System.out.println("cause 类型: " + ex.getCause().getClass().getSimpleName());

        section("TypeNotPresentException-ctor");
        Throwable cause = new NoClassDefFoundError("com/example/Ghost");
        TypeNotPresentException e = new TypeNotPresentException("com.example.Ghost", cause);
        System.out.println("typeName: " + e.typeName());
        System.out.println("消息: " + e.getMessage());
        System.out.println("getCause() 返回传入的 cause 本身: " + (e.getCause() == cause));
        TypeNotPresentException noCause = new TypeNotPresentException("com.example.Gone", null);
        System.out.println("cause 为 null 时 getCause(): " + noCause.getCause());

        section("typeName-basic");
        TypeNotPresentException missing = new TypeNotPresentException("java.util.MissingList", null);
        System.out.println("typeName(): " + missing.typeName());
        String name = missing.typeName();
        System.out.println("多次调用返回同一个字符串引用: " + (name == missing.typeName()));
    }
}

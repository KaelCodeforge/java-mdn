import java.util.IllegalFormatConversionException;

/** IllegalFormatConversionException 的成员示例：构造、getConversion、getArgumentClass、getMessage 与真实触发 */
public class IllegalFormatConversionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("IllegalFormatConversionException-class");
        try {
            String.format("%d", "abc");
        } catch (IllegalFormatConversionException ex) {
            System.out.println("String.format(\"%d\", \"abc\") 抛: " + ex.getClass().getName());
            System.out.println("conversion=" + ex.getConversion() + "，argumentClass=" + ex.getArgumentClass().getName());
            System.out.println("message=" + ex.getMessage());
        }
        try {
            String.format("%f", 42);
        } catch (IllegalFormatConversionException ex) {
            System.out.println("String.format(\"%f\", 42) 抛: " + ex.getMessage());
        }
        System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatConversionException('d', String.class) instanceof RuntimeException));

        section("IllegalFormatConversionException-ctor");
        IllegalFormatConversionException ctorEx = new IllegalFormatConversionException('d', String.class);
        System.out.println("构造后读取 conversion=" + ctorEx.getConversion() + "，argumentClass=" + ctorEx.getArgumentClass().getName());
        System.out.println("getMessage(): " + ctorEx.getMessage());
        try {
            new IllegalFormatConversionException('d', null);
        } catch (NullPointerException npe) {
            System.out.println("argumentClass 为 null 抛: " + npe.getClass().getSimpleName());
        }

        section("getConversion");
        System.out.println("new('d', String.class).getConversion(): " + new IllegalFormatConversionException('d', String.class).getConversion());
        System.out.println("new('c', Integer.class).getConversion(): " + new IllegalFormatConversionException('c', Integer.class).getConversion());
        try {
            String.format("%d", "abc");
        } catch (IllegalFormatConversionException ex) {
            System.out.println("真实异常的 getConversion(): " + ex.getConversion());
        }

        section("getArgumentClass");
        Class<?> argClass = String.class;
        IllegalFormatConversionException argEx = new IllegalFormatConversionException('d', argClass);
        System.out.println("getArgumentClass(): " + argEx.getArgumentClass().getName());
        System.out.println("返回构造时传入的同一个 Class 引用: " + (argEx.getArgumentClass() == argClass));
        try {
            String.format("%d", 1.5);
        } catch (IllegalFormatConversionException ex) {
            System.out.println("double 配 %d 的 argumentClass: " + ex.getArgumentClass().getName());
        }
        try {
            String.format("%d", new int[] {1, 2});
        } catch (IllegalFormatConversionException ex) {
            System.out.println("int[] 配 %d 的 argumentClass: " + ex.getArgumentClass().getName());
        }

        section("getMessage");
        System.out.println(new IllegalFormatConversionException('d', String.class).getMessage());
        System.out.println("格式是 <转换符> != <类型名>: " + new IllegalFormatConversionException('c', Integer.class).getMessage().equals("c != java.lang.Integer"));
        try {
            String.format("%d", "abc");
        } catch (IllegalFormatConversionException ex) {
            System.out.println("抛出时的 getMessage(): " + ex.getMessage());
        }
        try {
            String.format("%d", new int[] {1, 2});
        } catch (IllegalFormatConversionException ex) {
            System.out.println("数组参数的 getMessage(): " + ex.getMessage());
        }
    }
}

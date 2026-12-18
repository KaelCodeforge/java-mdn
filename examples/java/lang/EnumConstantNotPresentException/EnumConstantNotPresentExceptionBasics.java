/**
 * EnumConstantNotPresentException：按名字取不到的枚举常量。
 */
public class EnumConstantNotPresentExceptionBasics {

    enum Color {
        RED, GREEN
    }

    enum Priority {
        LOW, HIGH
    }

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("constructor-message");
        EnumConstantNotPresentException e = new EnumConstantNotPresentException(Color.class, "BLUE");
        System.out.println("getMessage(): " + e.getMessage());
        System.out.println("toString(): " + e);
        System.out.println("getClass().getName(): " + e.getClass().getName());

        section("enumType");
        System.out.println("enumType() == Color.class: " + (e.enumType() == Color.class));
        System.out.println("enumType().getName(): " + e.enumType().getName());
        System.out.println("enumType().getSimpleName(): " + e.enumType().getSimpleName());
        System.out.println("enumType().isEnum(): " + e.enumType().isEnum());
        EnumConstantNotPresentException other = new EnumConstantNotPresentException(Priority.class, "URGENT");
        System.out.println("另一个枚举: " + other.enumType().getSimpleName() + " -> " + other.getMessage());

        section("constantName");
        System.out.println("constantName(): " + e.constantName());
        System.out.println("constantName() 大小写敏感: " + new EnumConstantNotPresentException(Color.class, "red").constantName());
        System.out.println("other.constantName(): " + other.constantName());

        section("existing-constant-check");
        boolean exists = false;
        for (Color c : Color.values()) {
            if (c.name().equals(e.constantName())) {
                exists = true;
            }
        }
        System.out.println("枚举中是否存在 " + e.constantName() + ": " + exists);

        section("runtime-exception");
        System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
        System.out.println("是非受检异常，可被 catch RuntimeException 捕获: " + (e.getCause() == null));
        try {
            throw e;
        } catch (RuntimeException caught) {
            System.out.println("捕获到: " + caught.getMessage() + " [" + caught.getClass().getSimpleName() + "]");
        }

        section("nested-enum-name");
        EnumConstantNotPresentException state = new EnumConstantNotPresentException(Thread.State.class, "SLEEPING");
        System.out.println("嵌套枚举的消息: " + state.getMessage());
        System.out.println("constantName(): " + state.constantName());
    }
}

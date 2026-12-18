/**
 * Void.TYPE 字段示例。
 */
public class VoidTypeJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {
        section("TYPE-primitive");
        System.out.println("Void.TYPE.getName() -> " + Void.TYPE.getName());
        System.out.println("Void.TYPE.isPrimitive() -> " + Void.TYPE.isPrimitive());
        System.out.println("Void.TYPE == void.class -> " + (Void.TYPE == void.class));
        System.out.println("Void.TYPE == Void.class -> " + (Void.TYPE == Void.class));

        section("TYPE-generic-type");
        Class<Void> type = Void.TYPE;
        System.out.println("赋值给 Class<Void> 后仍是 void.class -> " + (type == void.class));
        System.out.println("Class<Void> 的运行时类型 -> " + type.getClass().getName());

        section("TYPE-reflection");
        System.out.println("Runnable.run 返回类型 -> "
                + Runnable.class.getMethod("run").getReturnType());
        System.out.println("Runnable.run 返回类型 == Void.TYPE -> "
                + (Runnable.class.getMethod("run").getReturnType() == Void.TYPE));
        System.out.println("Runnable.run 返回类型 == Void.class -> "
                + (Runnable.class.getMethod("run").getReturnType() == Void.class));
    }
}

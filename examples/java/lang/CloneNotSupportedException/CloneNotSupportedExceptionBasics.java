/**
 * CloneNotSupportedException 类页示例。
 */
public class CloneNotSupportedExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Plain {
        Object copy() throws CloneNotSupportedException {
            return super.clone();
        }
    }

    static class Copyable implements Cloneable {
        int value;

        Copyable(int value) {
            this.value = value;
        }

        @Override
        public Copyable clone() throws CloneNotSupportedException {
            return (Copyable) super.clone();
        }
    }

    static class Refusing implements Cloneable {
        @Override
        public Object clone() throws CloneNotSupportedException {
            throw new CloneNotSupportedException("这个对象不允许被克隆");
        }
    }

    public static void main(String[] args) {
        section("clone-without-cloneable");
        try {
            new Plain().copy();
        } catch (CloneNotSupportedException e) {
            System.out.println("未实现 Cloneable -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是 Exception -> " + (e instanceof Exception));
        }

        section("clone-with-cloneable");
        Copyable original = new Copyable(42);
        try {
            Copyable copy = original.clone();
            System.out.println("克隆出的值 -> " + copy.value);
            System.out.println("是同一个对象吗 -> " + (copy == original));
        } catch (CloneNotSupportedException e) {
            System.out.println("不会走到这里");
        }

        section("custom-throw");
        try {
            new Refusing().clone();
        } catch (Exception e) {
            System.out.println("按 Exception 捕获 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}

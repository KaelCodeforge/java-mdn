import java.lang.annotation.Retention;
import java.lang.reflect.Method;

/** Override：声明方法重写了父类型中的方法，由编译器校验签名 */
public class OverrideJob113 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static class Animal {
        String sound() {
            return "...";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "woof";
        }
    }

    interface Greeter {
        String greet(String name);
    }

    static class FormalGreeter implements Greeter {
        @Override
        public String greet(String name) {
            return "Hello, " + name;
        }
    }

    static class Value {
        final int v;

        Value(int v) {
            this.v = v;
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof Value)) {
                return false;
            }
            return ((Value) other).v == v;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(v);
        }
    }

    public static void main(String[] args) throws Exception {
        section("override-superclass");
        Animal animal = new Dog();
        System.out.println("animal.sound(): " + animal.sound());

        section("override-interface");
        Greeter greeter = new FormalGreeter();
        System.out.println("greeter.greet(\"Tom\"): " + greeter.greet("Tom"));

        section("override-object-method");
        Value a = new Value(1);
        Value b = new Value(1);
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.hashCode() == b.hashCode(): " + (a.hashCode() == b.hashCode()));

        section("source-retention");
        Retention retention = Override.class.getAnnotation(Retention.class);
        System.out.println("Retention -> " + retention.value());
        Method sound = Dog.class.getDeclaredMethod("sound");
        System.out.println("运行期读到 @Override -> " + sound.getAnnotation(Override.class));
    }
}

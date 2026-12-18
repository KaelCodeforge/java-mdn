import java.util.EventListener;
import java.util.TooManyListenersException;

/** TooManyListenersException：单播事件源只允许注册一个监听器。 */
public class TooManyListenersExceptionDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 只能注册一个监听器的事件源。 */
    static class UnicastSource {
        private EventListener listener;

        void addListener(EventListener listener) throws TooManyListenersException {
            if (this.listener != null) {
                throw new TooManyListenersException("单播事件源只允许注册一个监听器");
            }
            this.listener = listener;
        }

        EventListener listener() {
            return listener;
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        UnicastSource source = new UnicastSource();
        EventListener first = new EventListener() {
        };
        EventListener second = new EventListener() {
        };
        try {
            source.addListener(first);
            System.out.println("注册第一个监听器成功 -> " + (source.listener() == first));
            source.addListener(second);
        } catch (TooManyListenersException e) {
            System.out.println("注册第二个监听器抛出 -> " + e.getClass().getName());
            System.out.println("getMessage() -> " + e.getMessage());
            System.out.println("是受检异常 Exception -> " + (e instanceof Exception));
            System.out.println("是 RuntimeException -> " + RuntimeException.class.isInstance(e));
            System.out.println("原监听器保持不变 -> " + (source.listener() == first));
        }

        section("constructors-no-arg");
        TooManyListenersException noArg = new TooManyListenersException();
        System.out.println("getMessage() -> " + noArg.getMessage());
        System.out.println("getCause()   -> " + noArg.getCause());
        System.out.println("toString()   -> " + noArg);

        section("constructors-message");
        TooManyListenersException withMessage =
                new TooManyListenersException("已经有监听器了");
        System.out.println("getMessage() -> " + withMessage.getMessage());
        System.out.println("toString()   -> " + withMessage);
        TooManyListenersException nullMessage = new TooManyListenersException(null);
        System.out.println("消息为 null 时 getMessage() -> " + nullMessage.getMessage());
    }
}

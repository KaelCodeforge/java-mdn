import java.util.Observable;
import java.util.Observer;

/** Observer：实现观察者、接收 Observable 的通知参数。 */
@SuppressWarnings("deprecation")
public class ObserverBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 被观察的计数器，数值变化后置位变更标记并通知。 */
    static class Counter extends Observable {
        private int value;

        void increment() {
            value++;
            setChanged();
        }

        int value() {
            return value;
        }
    }

    /** 记录每次 update 收到的参数。 */
    static class Recorder implements Observer {
        final String name;
        final StringBuilder log = new StringBuilder();

        Recorder(String name) {
            this.name = name;
        }

        @Override
        public void update(Observable source, Object argument) {
            log.append('[').append(argument).append(']');
        }
    }

    public static void main(String[] args) {
        section("class-overview");
        Counter counter = new Counter();
        Recorder first = new Recorder("first");
        Recorder second = new Recorder("second");
        counter.addObserver(first);
        counter.addObserver(second);
        counter.increment();
        counter.notifyObservers("value=" + counter.value());
        System.out.println("counter 的值 -> " + counter.value());
        System.out.println("first 收到 -> " + first.log);
        System.out.println("second 收到 -> " + second.log);

        section("update-basic");
        Counter source = new Counter();
        final Object[] seen = new Object[2];
        Observer lambda = (observable, argument) -> {
            seen[0] = observable;
            seen[1] = argument;
        };
        source.addObserver(lambda);
        source.increment();
        source.notifyObservers("changed");
        System.out.println("第一个参数就是被观察对象 -> " + (seen[0] == source));
        System.out.println("第二个参数是 notifyObservers 传入的值 -> " + seen[1]);

        section("update-no-arg");
        Counter noArgSource = new Counter();
        Recorder noArgRecorder = new Recorder("noArg");
        noArgSource.addObserver(noArgRecorder);
        noArgSource.increment();
        noArgSource.notifyObservers();
        System.out.println("无参 notifyObservers 时收到的参数 -> " + noArgRecorder.log);

        section("update-unchanged");
        Counter unchanged = new Counter();
        Recorder quiet = new Recorder("quiet");
        unchanged.addObserver(quiet);
        unchanged.notifyObservers("不会被送达");
        System.out.println("未调用 setChanged 时通知，日志为空 -> [" + quiet.log + "]");
    }
}

// @require-jdk 17
/**
 * IllegalCallerException：调用者身份检查失败的示例。
 */
public class IllegalCallerExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("caller-frame-available");
        class Probe {
            Class<?> whoCalledMe() {
                return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
            }
        }
        System.out.println("getCallerClass() 返回调用者 -> " + new Probe().whoCalledMe().getSimpleName());

        section("no-caller-frame");
        try {
            StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
        } catch (IllegalCallerException e) {
            System.out.println("main 顶层直接调用 -> " + e.getClass().getName());
            System.out.println("异常消息 -> " + e.getMessage());
        }

        section("custom-caller-check");
        class Guard {
            void check() {
                Class<?> caller = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
                if (caller != IllegalCallerExceptionBasics.class) {
                    throw new IllegalCallerException("不允许的调用方: " + caller.getSimpleName());
                }
            }
        }
        new Guard().check();
        System.out.println("来自本类的调用 -> 通过");

        section("custom-caller-rejected");
        class Guard2 {
            void check() {
                Class<?> caller = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
                if (caller != IllegalCallerExceptionBasics.class) {
                    throw new IllegalCallerException("不允许的调用方: " + caller.getSimpleName());
                }
            }
        }
        class Intruder {
            void call(Guard2 guard) {
                guard.check();
            }
        }
        try {
            new Intruder().call(new Guard2());
        } catch (IllegalCallerException e) {
            System.out.println("Intruder 调用被拒绝 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

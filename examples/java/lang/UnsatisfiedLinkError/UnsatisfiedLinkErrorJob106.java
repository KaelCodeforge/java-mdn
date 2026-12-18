/**
 * UnsatisfiedLinkError 类页示例。
 */
public class UnsatisfiedLinkErrorJob106 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static native void missingNativeMethod();

    public static void main(String[] args) {
        section("missing-native-method");
        try {
            missingNativeMethod();
        } catch (UnsatisfiedLinkError e) {
            System.out.println("调用未实现的 native 方法 -> " + e.getClass().getName());
            System.out.println("是 LinkageError -> " + (e instanceof LinkageError));
            System.out.println("消息 -> " + e.getMessage());
        }

        section("load-library-missing");
        try {
            System.loadLibrary("no_such_native_library_106");
        } catch (UnsatisfiedLinkError e) {
            System.out.println("加载不存在的本地库 -> " + e.getClass().getSimpleName());
            System.out.println("消息 -> " + e.getMessage());
        }

        section("throw-and-catch");
        try {
            throw new UnsatisfiedLinkError("本地库缺少符号");
        } catch (LinkageError e) {
            System.out.println("按 LinkageError 捕获 -> " + e.getClass().getName());
            System.out.println("消息 -> " + e.getMessage());
        }
    }
}

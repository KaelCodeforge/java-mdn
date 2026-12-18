// @require-jdk 17
import java.lang.StackWalker.Option;
import java.lang.StackWalker.StackFrame;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** StackWalker 的用法：遍历栈帧、读取调用者类、按选项控制栈帧信息 */
public class StackWalkerBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static List<String> innerWalk() {
        return StackWalker.getInstance().walk(stream -> stream.limit(5)
                .map(frame -> frame.getClassName() + "." + frame.getMethodName())
                .collect(Collectors.toList()));
    }

    static List<String> outerWalk() {
        return innerWalk();
    }

    static class Helper {
        static Class<?> callerOfHelper() {
            return StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).getCallerClass();
        }
    }

    public static void main(String[] args) {
        section("class-walk");
        System.out.println("从深到浅: " + outerWalk());

        section("getInstance");
        StackWalker plain = StackWalker.getInstance();
        StackWalker keepClass = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
        StackWalker both = StackWalker.getInstance(
                Set.of(Option.RETAIN_CLASS_REFERENCE, Option.SHOW_REFLECT_FRAMES));
        StackWalker shallow = StackWalker.getInstance(Set.<Option>of(), 8);
        System.out.println("plain 是单例: " + (plain == StackWalker.getInstance()));
        System.out.println("空选项也复用默认实例: " + (StackWalker.getInstance(Set.<Option>of()) == plain));
        System.out.println("带选项返回新实例: " + (keepClass != plain));
        System.out.println("多选项: " + (both != plain));
        System.out.println("带深度估计: " + (shallow != plain));
        try {
            StackWalker.getInstance(Set.<Option>of(), 0);
        } catch (IllegalArgumentException e) {
            System.out.println("estimateDepth<=0: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        section("walk");
        int depth = StackWalker.getInstance().walk(stream -> (int) stream.count());
        System.out.println("在 main 中直接调用时只有 1 帧以上: " + (depth >= 1));
        List<String> firstTwo = outerWalk().subList(0, 2);
        System.out.println("只看前两帧: " + firstTwo);
        AtomicReference<Stream<StackFrame>> leaked = new AtomicReference<>();
        StackWalker.getInstance().walk(stream -> {
            leaked.set(stream);
            return null;
        });
        try {
            leaked.get().count();
        } catch (IllegalStateException e) {
            System.out.println("复用已关闭的流: " + e.getClass().getSimpleName());
        }

        section("forEach");
        List<String> visited = new ArrayList<>();
        StackWalker.getInstance().forEach(frame -> visited.add(frame.getMethodName()));
        System.out.println("forEach 首帧是当前方法: " + visited.get(0));
        System.out.println("forEach 至少访问 1 帧: " + (visited.size() >= 1));

        section("getCallerClass");
        System.out.println("helper 的调用者: " + Helper.callerOfHelper().getSimpleName());
        try {
            StackWalker.getInstance().getCallerClass();
        } catch (UnsupportedOperationException e) {
            System.out.println("未开 RETAIN_CLASS_REFERENCE: " + e.getClass().getSimpleName());
        }
        try {
            StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).getCallerClass();
        } catch (IllegalCallerException e) {
            System.out.println("从栈底帧调用: " + e.getClass().getSimpleName());
        }

        section("stack-frame");
        StackFrame frame = StackWalker.getInstance().walk(stream -> stream
                .filter(f -> f.getMethodName().equals("main"))
                .findFirst()
                .orElseThrow(IllegalStateException::new));
        System.out.println("类名: " + frame.getClassName());
        System.out.println("方法名: " + frame.getMethodName());
        System.out.println("源文件名: " + frame.getFileName());
        System.out.println("是 native 方法: " + frame.isNativeMethod());
        try {
            frame.getDeclaringClass();
        } catch (UnsupportedOperationException e) {
            System.out.println("未开 RETAIN_CLASS_REFERENCE 时取声明类: " + e.getClass().getSimpleName());
        }
        StackFrame retained = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).walk(stream -> stream
                .filter(f -> f.getMethodName().equals("main"))
                .findFirst()
                .orElseThrow(IllegalStateException::new));
        System.out.println("开选项后的声明类: " + retained.getDeclaringClass().getSimpleName());
        StackTraceElement element = retained.toStackTraceElement();
        System.out.println("转 StackTraceElement: " + element.getClassName() + "." + element.getMethodName());

        section("option");
        System.out.println("全部选项: " + Arrays.toString(Option.values()));
        try {
            Method defaultWalk = StackWalkerBasics.class.getDeclaredMethod("reflectionFrames", boolean.class);
            Object hiddenByDefault = defaultWalk.invoke(null, false);
            Object shownByOption = defaultWalk.invoke(null, true);
            System.out.println("默认不显示反射帧: " + !Boolean.TRUE.equals(hiddenByDefault));
            System.out.println("SHOW_REFLECT_FRAMES 显示反射帧: " + Boolean.TRUE.equals(shownByOption));
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    static boolean reflectionFrames(boolean showReflect) {
        StackWalker walker = showReflect
                ? StackWalker.getInstance(Option.SHOW_REFLECT_FRAMES)
                : StackWalker.getInstance();
        return walker.walk(stream -> stream.anyMatch(f -> f.getClassName().contains("reflect")));
    }
}

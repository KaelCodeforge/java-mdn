import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;

public class ThrowableBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) throws Exception {

        section("constructors-noarg");
        Throwable noarg = new Throwable();
        System.out.println("消息: " + noarg.getMessage() + "，原因: " + noarg.getCause());
        System.out.println("栈顶是当前方法: " + noarg.getStackTrace()[0].getMethodName());

        section("constructors-message");
        Throwable withMessage = new Throwable("出错了");
        System.out.println("消息: " + withMessage.getMessage() + "，原因: " + withMessage.getCause());
        withMessage.initCause(new IllegalArgumentException("后来补上的原因"));
        System.out.println("之后 initCause: " + withMessage.getCause());

        section("constructors-message-cause");
        Throwable root = new IllegalArgumentException("根因");
        Throwable withBoth = new Throwable("外层出错", root);
        System.out.println("消息: " + withBoth.getMessage());
        System.out.println("原因就是传入的对象: " + (withBoth.getCause() == root));
        Throwable nullCause = new Throwable("没有原因", null);
        System.out.println("cause 传 null 时 getCause: " + nullCause.getCause());
        Throwable nullMessage = new Throwable(null, root);
        System.out.println("message 传 null 时 getMessage: " + nullMessage.getMessage() + "，原因仍在: " + (nullMessage.getCause() == root));

        section("constructors-cause");
        IllegalStateException cause = new IllegalStateException("状态不对");
        Throwable wrapped = new Throwable(cause);
        System.out.println("消息取自 cause.toString(): " + wrapped.getMessage());
        System.out.println("原因就是传入的对象: " + (wrapped.getCause() == cause));
        Throwable nullOnly = new Throwable((Throwable) null);
        System.out.println("cause 为 null 时消息: " + nullOnly.getMessage() + "，原因: " + nullOnly.getCause());

        section("constructors-protected");
        class Immutable extends Exception {
            Immutable(String message) {
                super(message, null, false, false);
            }
        }
        Immutable immutable = new Immutable("不可变");
        immutable.addSuppressed(new IllegalStateException("被忽略"));
        immutable.setStackTrace(new StackTraceElement[]{new StackTraceElement("Fake", "call", "Fake.java", 1)});
        System.out.println("是 Throwable 的子类: " + (immutable instanceof Throwable));
        System.out.println("消息: " + immutable.getMessage());
        System.out.println("禁用抑制后 suppressed 长度: " + immutable.getSuppressed().length);
        System.out.println("不可写栈后 getStackTrace 长度: " + immutable.getStackTrace().length);

        section("addSuppressed-basic");
        Throwable primary = new IllegalStateException("主异常");
        Throwable second = new IllegalArgumentException("第二个");
        Throwable third = new RuntimeException("第三个");
        primary.addSuppressed(second);
        primary.addSuppressed(third);
        Throwable[] suppressed = primary.getSuppressed();
        System.out.println("数量: " + suppressed.length + "，顺序保留: " + (suppressed[0] == second && suppressed[1] == third));

        section("addSuppressed-self");
        Throwable self = new Throwable("自己");
        try {
            self.addSuppressed(self);
        } catch (IllegalArgumentException e) {
            System.out.println("自抑制: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("addSuppressed-null");
        Throwable holder = new Throwable("主异常");
        try {
            holder.addSuppressed(null);
        } catch (NullPointerException e) {
            System.out.println("传 null: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("addSuppressed-disabled");
        class QuietSuppress extends Exception {
            QuietSuppress() {
                super("禁用抑制", null, false, false);
            }
        }
        QuietSuppress quiet = new QuietSuppress();
        quiet.addSuppressed(new IllegalStateException("会被忽略"));
        System.out.println("禁用后长度: " + quiet.getSuppressed().length);
        try {
            quiet.addSuppressed(null);
        } catch (NullPointerException e) {
            System.out.println("仍然校验参数: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("fillInStackTrace-returns-this");
        Throwable refill = new Throwable("重填");
        Throwable returned = refill.fillInStackTrace();
        System.out.println("返回的是自身: " + (returned == refill));

        section("fillInStackTrace-top-frame");
        class Maker {
            Throwable make() {
                return new Throwable("创建");
            }
        }
        Throwable created = new Maker().make();
        System.out.println("创建时栈顶: " + created.getStackTrace()[0].getMethodName());
        created.fillInStackTrace();
        System.out.println("重填后栈顶: " + created.getStackTrace()[0].getMethodName());

        section("fillInStackTrace-not-writable");
        class QuietFill extends Exception {
            QuietFill() {
                super("不可写", null, false, false);
            }
        }
        QuietFill quietTrace = new QuietFill();
        Throwable returnedSame = quietTrace.fillInStackTrace();
        System.out.println("仍返回自身: " + (returnedSame == quietTrace));
        System.out.println("栈长度仍为: " + quietTrace.getStackTrace().length);

        section("getCause-none");
        Throwable none = new Throwable("无原因");
        System.out.println("默认 cause: " + none.getCause());
        Throwable explicitNull = new Throwable("显式 null", null);
        System.out.println("显式 null 仍是: " + explicitNull.getCause());

        section("getCause-constructor");
        IllegalArgumentException realRoot = new IllegalArgumentException("根因");
        Throwable outer = new IllegalStateException("外层", realRoot);
        System.out.println("getCause() 就是 root: " + (outer.getCause() == realRoot));
        Throwable wrapper = new Throwable(realRoot);
        System.out.println("只传 cause 的构造器: " + wrapper.getCause().getMessage());

        section("getCause-initCause");
        Throwable laterCause = new Throwable("外层");
        laterCause.initCause(new IllegalStateException("后来设置的原因"));
        System.out.println("getCause(): " + laterCause.getCause());

        section("getLocalizedMessage-default");
        Throwable localizedDefault = new Throwable("详情");
        System.out.println("默认 getLocalizedMessage: " + localizedDefault.getLocalizedMessage());
        System.out.println("与 getMessage 相同: " + localizedDefault.getLocalizedMessage().equals(localizedDefault.getMessage()));
        Throwable silent = new Throwable();
        System.out.println("无消息时: " + silent.getLocalizedMessage());

        section("getLocalizedMessage-override");
        class Localized extends Exception {
            Localized(String message) {
                super(message);
            }

            @Override
            public String getLocalizedMessage() {
                return "本地化[" + getMessage() + "]";
            }
        }
        Localized localized = new Localized("文件不存在");
        System.out.println("getLocalizedMessage: " + localized.getLocalizedMessage());
        System.out.println("toString 用的是本地化消息: " + localized.toString().endsWith(": 本地化[文件不存在]"));

        section("getMessage-basic");
        Throwable hasMessage = new Throwable("找不到文件");
        System.out.println("getMessage(): " + hasMessage.getMessage());
        Throwable noMessage = new Throwable();
        System.out.println("无参构造器: " + noMessage.getMessage());
        Throwable nullMessage2 = new Throwable((String) null);
        System.out.println("显式 null: " + nullMessage2.getMessage());
        Throwable fromCause = new Throwable(new IllegalStateException("原因"));
        System.out.println("只传 cause 时: " + fromCause.getMessage());

        section("getStackTrace-basic");
        Throwable traced = new Throwable("栈");
        StackTraceElement[] trace = traced.getStackTrace();
        System.out.println("有栈帧: " + (trace.length > 0));
        System.out.println("第 0 个是调用点: " + trace[0].getClassName() + "." + trace[0].getMethodName());

        section("getStackTrace-defensive-copy");
        Throwable copied = new Throwable("栈");
        StackTraceElement original = copied.getStackTrace()[0];
        StackTraceElement[] copy = copied.getStackTrace();
        copy[0] = new StackTraceElement("Fake", "call", "Fake.java", 1);
        System.out.println("改返回数组不影响下一次: " + copied.getStackTrace()[0].equals(original));
        System.out.println("原栈顶仍是: " + copied.getStackTrace()[0].getMethodName());

        section("getStackTrace-not-writable");
        class QuietTrace extends Exception {
            QuietTrace() {
                super("不可写栈", null, true, false);
            }
        }
        QuietTrace unwritable = new QuietTrace();
        System.out.println("不可写时长度: " + unwritable.getStackTrace().length);

        section("getSuppressed-none");
        Throwable noSuppressed = new Throwable("无抑制");
        Throwable[] empty = noSuppressed.getSuppressed();
        System.out.println("长度: " + empty.length);

        section("getSuppressed-twr");
        class ResourceClose implements AutoCloseable {
            @Override
            public void close() {
                throw new IllegalStateException("关闭失败");
            }
        }
        try {
            try (ResourceClose resource = new ResourceClose()) {
                throw new IllegalArgumentException("业务失败");
            }
        } catch (IllegalArgumentException e) {
            Throwable[] arisen = e.getSuppressed();
            System.out.println("主异常: " + e.getMessage());
            System.out.println("suppressed 数量: " + arisen.length + "，内容: " + arisen[0].getMessage());
        }

        section("getSuppressed-defensive-copy");
        Throwable suppressHolder = new Throwable("主");
        Throwable extra = new Throwable("附加");
        suppressHolder.addSuppressed(extra);
        Throwable[] firstRead = suppressHolder.getSuppressed();
        firstRead[0] = null;
        System.out.println("改返回数组不影响下一次: " + (suppressHolder.getSuppressed()[0] == extra));

        section("getSuppressed-disabled");
        class QuietSuppressed extends Exception {
            QuietSuppressed() {
                super("禁用抑制", null, false, true);
            }
        }
        QuietSuppressed disabled = new QuietSuppressed();
        disabled.addSuppressed(new IllegalStateException("被忽略"));
        System.out.println("禁用时长度: " + disabled.getSuppressed().length);

        section("initCause-basic");
        Throwable toInitialize = new Throwable("外层");
        IllegalStateException bottom = new IllegalStateException("底层");
        Throwable same = toInitialize.initCause(bottom);
        System.out.println("返回的是自身: " + (same == toInitialize));
        System.out.println("getCause() 就是传入对象: " + (toInitialize.getCause() == bottom));
        Throwable allowedNull = new Throwable("可空");
        allowedNull.initCause(null);
        System.out.println("initCause(null) 允许: " + allowedNull.getCause());

        section("initCause-twice");
        Throwable twice = new Throwable("外层");
        twice.initCause(new IllegalStateException("第一次"));
        try {
            twice.initCause(new IllegalStateException("第二次"));
        } catch (IllegalStateException e) {
            System.out.println("重复调用: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("initCause-self");
        Throwable selfCause = new Throwable("自己");
        try {
            selfCause.initCause(selfCause);
        } catch (IllegalArgumentException e) {
            System.out.println("自因: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("initCause-after-ctor-with-cause");
        Throwable builtWithCause = new Throwable("外层", new IllegalStateException("已有原因"));
        try {
            builtWithCause.initCause(new IllegalArgumentException("想覆盖"));
        } catch (IllegalStateException e) {
            System.out.println("构造器已带 cause: " + e.getClass().getSimpleName());
        }
        Throwable builtWithNull = new Throwable("外层", null);
        try {
            builtWithNull.initCause(new IllegalArgumentException("想补上"));
        } catch (IllegalStateException e) {
            System.out.println("显式传 null 也算已初始化: " + e.getClass().getSimpleName());
        }

        section("printStackTrace-noarg");
        PrintStream savedErr = System.err;
        ByteArrayOutputStream errBuf = new ByteArrayOutputStream();
        System.setErr(new PrintStream(errBuf, true, "UTF-8"));
        try {
            new Throwable("写入标准错误").printStackTrace();
        } finally {
            System.setErr(savedErr);
        }
        String errText = errBuf.toString("UTF-8");
        System.out.println("首行: " + errText.substring(0, errText.indexOf('\n')));
        System.out.println("第二行以 at 开头: " + errText.split("\n")[1].startsWith("\tat "));

        section("printStackTrace-printstream");
        ByteArrayOutputStream streamBuf = new ByteArrayOutputStream();
        new IllegalStateException("打印到流").printStackTrace(new PrintStream(streamBuf, true, "UTF-8"));
        String streamText = streamBuf.toString("UTF-8");
        System.out.println("首行: " + streamText.substring(0, streamText.indexOf('\n')));

        section("printStackTrace-printwriter");
        StringWriter writer = new StringWriter();
        new Throwable("打印到 Writer").printStackTrace(new PrintWriter(writer));
        String writerText = writer.toString();
        System.out.println("首行: " + writerText.substring(0, writerText.indexOf('\n')));

        section("printStackTrace-cause-and-suppressed");
        class ResourceRich implements AutoCloseable {
            @Override
            public void close() {
                throw new IllegalStateException("关闭时出错");
            }
        }
        ByteArrayOutputStream richBuf = new ByteArrayOutputStream();
        try {
            try (ResourceRich resource = new ResourceRich()) {
                throw new IllegalArgumentException("处理时出错");
            }
        } catch (IllegalArgumentException e) {
            e.initCause(new UnsupportedOperationException("根本原因"));
            e.printStackTrace(new PrintStream(richBuf, true, "UTF-8"));
        }
        String richText = richBuf.toString("UTF-8");
        System.out.println("包含 Suppressed: " + richText.contains("Suppressed: java.lang.IllegalStateException: 关闭时出错"));
        System.out.println("包含 Caused by: " + richText.contains("Caused by: java.lang.UnsupportedOperationException: 根本原因"));

        section("setStackTrace-replace");
        Throwable forged = new Throwable("伪造栈");
        StackTraceElement frame = new StackTraceElement("com.example.Fake", "call", "Fake.java", 42);
        forged.setStackTrace(new StackTraceElement[]{frame});
        StackTraceElement[] forgedTrace = forged.getStackTrace();
        System.out.println("长度: " + forgedTrace.length + "，第一条: " + forgedTrace[0]);

        section("setStackTrace-copy");
        Throwable copiedTrace = new Throwable("复制");
        StackTraceElement[] input = new StackTraceElement[]{new StackTraceElement("com.example.A", "one", "A.java", 1)};
        copiedTrace.setStackTrace(input);
        input[0] = new StackTraceElement("com.example.B", "two", "B.java", 2);
        System.out.println("事后改传入数组不影响: " + copiedTrace.getStackTrace()[0].getMethodName());

        section("setStackTrace-null");
        Throwable rejectsNull = new Throwable("空数组");
        try {
            rejectsNull.setStackTrace(null);
        } catch (NullPointerException e) {
            System.out.println("传 null: " + e.getClass().getSimpleName());
        }

        section("setStackTrace-null-element");
        Throwable rejectsElement = new Throwable("空元素");
        try {
            rejectsElement.setStackTrace(new StackTraceElement[]{null});
        } catch (NullPointerException e) {
            System.out.println("元素含 null: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        section("setStackTrace-not-writable");
        class QuietSet extends Exception {
            QuietSet() {
                super("不可写栈", null, true, false);
            }
        }
        QuietSet fixed = new QuietSet();
        fixed.setStackTrace(new StackTraceElement[]{new StackTraceElement("Fake", "call", "Fake.java", 1)});
        System.out.println("不可写时仍为空: " + fixed.getStackTrace().length);
        try {
            fixed.setStackTrace(null);
        } catch (NullPointerException e) {
            System.out.println("但仍校验参数: " + e.getClass().getSimpleName());
        }

        section("toString-no-message");
        Throwable bare = new Throwable();
        System.out.println("无消息: " + bare.toString());

        section("toString-message");
        Throwable described = new Throwable("文件缺失");
        System.out.println("有消息: " + described.toString());
        System.out.println("异常子类: " + new IllegalStateException("参数非法"));

        section("toString-localized");
        class LocalizedToString extends Exception {
            LocalizedToString(String message) {
                super(message);
            }

            @Override
            public String getLocalizedMessage() {
                return "本地化[" + getMessage() + "]";
            }
        }
        LocalizedToString localizedMessage = new LocalizedToString("磁盘已满");
        System.out.println("本地化消息: " + localizedMessage.getLocalizedMessage());
        System.out.println("toString 末尾: " + localizedMessage.toString().substring(localizedMessage.toString().indexOf(": ")));
    }
}

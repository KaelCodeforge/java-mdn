import java.util.IllformedLocaleException;
import java.util.Locale;

/** IllformedLocaleException 的成员示例：类用法、构造器与 getErrorIndex */
public class IllformedLocaleExceptionBasics {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        section("IllformedLocaleException-class");
        try {
            Locale.Builder builder = new Locale.Builder();
            builder.setLanguageTag("en_US");
        } catch (IllformedLocaleException e) {
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("是 RuntimeException: " + (e instanceof RuntimeException));
            System.out.println("消息: " + e.getMessage());
            System.out.println("错误索引: " + e.getErrorIndex());
        }
        try {
            new Locale.Builder().setLanguageTag("zh-");
        } catch (IllformedLocaleException e) {
            System.out.println("zh- 的消息: " + e.getMessage());
            System.out.println("zh- 的错误索引: " + e.getErrorIndex());
        }

        section("constructors-basic");
        IllformedLocaleException noArg = new IllformedLocaleException();
        System.out.println("无参 getMessage(): " + noArg.getMessage());
        System.out.println("无参 getErrorIndex(): " + noArg.getErrorIndex());
        IllformedLocaleException messageOnly = new IllformedLocaleException("语言标签不合法");
        System.out.println("带消息 getMessage(): " + messageOnly.getMessage());
        System.out.println("带消息 getErrorIndex(): " + messageOnly.getErrorIndex());
        IllformedLocaleException withIndex = new IllformedLocaleException("空子标签", 3);
        System.out.println("带索引 getMessage(): " + withIndex.getMessage());
        System.out.println("带索引 getErrorIndex(): " + withIndex.getErrorIndex());
        IllformedLocaleException negative = new IllformedLocaleException("索引未知", -1);
        System.out.println("负索引 getMessage(): " + negative.getMessage());
        System.out.println("负索引 getErrorIndex(): " + negative.getErrorIndex());

        section("getErrorIndex-basic");
        System.out.println("默认构造的 getErrorIndex(): " + new IllformedLocaleException().getErrorIndex());
        System.out.println("手动指定的索引: " + new IllformedLocaleException("bad", 4).getErrorIndex());
        try {
            new Locale.Builder().setLanguage("123");
        } catch (IllformedLocaleException e) {
            System.out.println("Locale.Builder 报出的索引: " + e.getErrorIndex());
        }
    }
}

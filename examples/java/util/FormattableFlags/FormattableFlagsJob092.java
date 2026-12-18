import java.util.Formattable;
import java.util.FormattableFlags;
import java.util.Formatter;
import java.util.Locale;

/**
 * FormattableFlags 示例：类页概览、LEFT_JUSTIFY、UPPERCASE、ALTERNATE。
 */
public class FormattableFlagsJob092 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    public static void main(String[] args) {
        secClassOverview();
        secLeftJustify();
        secUppercase();
        secAlternate();
    }

    static void secClassOverview() {
        section("FormattableFlags-class-overview");
        class Tag implements Formattable {
            private final String name;

            Tag(String name) {
                this.name = name;
            }

            @Override
            public void formatTo(Formatter formatter, int flags, int width, int precision) {
                String out = name;
                if ((flags & FormattableFlags.UPPERCASE) != 0) {
                    out = out.toUpperCase(formatter.locale());
                }
                if ((flags & FormattableFlags.ALTERNATE) != 0) {
                    out = "<" + out + ">";
                }
                if (width > out.length()) {
                    StringBuilder sb = new StringBuilder(out);
                    while (sb.length() < width) {
                        if ((flags & FormattableFlags.LEFT_JUSTIFY) != 0) {
                            sb.append(' ');
                        } else {
                            sb.insert(0, ' ');
                        }
                    }
                    out = sb.toString();
                }
                formatter.format("%s", out);
            }
        }
        Tag tag = new Tag("java");
        System.out.println("默认 %s -> [" + String.format(Locale.ROOT, "%s", tag) + "]");
        System.out.println("大写 %S -> [" + String.format(Locale.ROOT, "%S", tag) + "]");
        System.out.println("替代形式 %#s -> [" + String.format(Locale.ROOT, "%#s", tag) + "]");
        System.out.println("左对齐 %-8s -> [" + String.format(Locale.ROOT, "%-8s", tag) + "]");
        System.out.println("未设置左对齐 %8s -> [" + String.format(Locale.ROOT, "%8s", tag) + "]");
    }

    static void secLeftJustify() {
        section("LEFT_JUSTIFY-basic");
        System.out.println("LEFT_JUSTIFY = " + FormattableFlags.LEFT_JUSTIFY);
        System.out.println("二进制 = " + Integer.toBinaryString(FormattableFlags.LEFT_JUSTIFY));
        System.out.println("与 UPPERCASE 按位或 = " + (FormattableFlags.LEFT_JUSTIFY | FormattableFlags.UPPERCASE));
        class Pad implements Formattable {
            @Override
            public void formatTo(Formatter formatter, int flags, int width, int precision) {
                StringBuilder sb = new StringBuilder("ok");
                while (width > sb.length()) {
                    if ((flags & FormattableFlags.LEFT_JUSTIFY) != 0) {
                        sb.append(' ');
                    } else {
                        sb.insert(0, ' ');
                    }
                }
                formatter.format("%s", sb.toString());
            }
        }
        Pad pad = new Pad();
        System.out.println("左对齐 %-6s: |" + String.format(Locale.ROOT, "%-6s", pad) + "|");
        System.out.println("未设置时右对齐 %6s: |" + String.format(Locale.ROOT, "%6s", pad) + "|");
    }

    static void secUppercase() {
        section("UPPERCASE-basic");
        System.out.println("UPPERCASE = " + FormattableFlags.UPPERCASE);
        System.out.println("二进制 = " + Integer.toBinaryString(FormattableFlags.UPPERCASE));
        class Greeting implements Formattable {
            private final String text;

            Greeting(String text) {
                this.text = text;
            }

            @Override
            public void formatTo(Formatter formatter, int flags, int width, int precision) {
                String out = text;
                if ((flags & FormattableFlags.UPPERCASE) != 0) {
                    out = out.toUpperCase(formatter.locale());
                }
                formatter.format("%s", out);
            }
        }
        Greeting greeting = new Greeting("hello");
        System.out.println("小写 %s: " + String.format(Locale.ROOT, "%s", greeting));
        System.out.println("大写 %S: " + String.format(Locale.ROOT, "%S", greeting));
    }

    static void secAlternate() {
        section("ALTERNATE-basic");
        System.out.println("ALTERNATE = " + FormattableFlags.ALTERNATE);
        System.out.println("二进制 = " + Integer.toBinaryString(FormattableFlags.ALTERNATE));
        System.out.println("三个标志全部按位或 = "
                + (FormattableFlags.LEFT_JUSTIFY | FormattableFlags.UPPERCASE | FormattableFlags.ALTERNATE));
        class Version implements Formattable {
            @Override
            public void formatTo(Formatter formatter, int flags, int width, int precision) {
                String out = "1.2";
                if ((flags & FormattableFlags.ALTERNATE) != 0) {
                    out = "v" + out;
                }
                formatter.format("%s", out);
            }
        }
        Version version = new Version();
        System.out.println("不带 #: " + String.format(Locale.ROOT, "%s", version));
        System.out.println("带 # 即 %#s: " + String.format(Locale.ROOT, "%#s", version));
    }
}

import java.util.Formattable;
import java.util.FormattableFlags;
import java.util.Formatter;
import java.util.Locale;

/**
 * Formattable 接口与 formatTo 方法示例。
 */
public class FormattableDemo {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    /** 支持 %s 的各种标志、宽度和精度的自定义格式类型。 */
    static class Badge implements Formattable {
        private final String name;
        private final String code;

        Badge(String name, String code) {
            this.name = name;
            this.code = code;
        }

        @Override
        public void formatTo(Formatter formatter, int flags, int width, int precision) {
            boolean alternate = (flags & FormattableFlags.ALTERNATE) == FormattableFlags.ALTERNATE;
            String out = alternate ? code : name;
            if (precision != -1) {
                if (precision <= 0) {
                    out = "";
                } else if (out.length() > precision) {
                    out = out.substring(0, precision - 1) + "*";
                }
            }
            if ((flags & FormattableFlags.UPPERCASE) == FormattableFlags.UPPERCASE) {
                out = out.toUpperCase(formatter.locale());
            }
            if (width != -1 && width > out.length()) {
                StringBuilder sb = new StringBuilder(out);
                while (sb.length() < width) {
                    if ((flags & FormattableFlags.LEFT_JUSTIFY) == FormattableFlags.LEFT_JUSTIFY) {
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

    public static void main(String[] args) {
        section("class-custom-format");
        Badge badge = new Badge("Huge Fruit, Inc.", "HUGE");
        System.out.println("默认 %s -> [" + String.format(Locale.ROOT, "%s", badge) + "]");
        System.out.println("大写 %S -> [" + String.format(Locale.ROOT, "%S", badge) + "]");
        System.out.println("替代形式 %#s -> [" + String.format(Locale.ROOT, "%#s", badge) + "]");
        System.out.println("右对齐 %20s -> [" + String.format(Locale.ROOT, "%20s", badge) + "]");
        System.out.println("左对齐 %-20s -> [" + String.format(Locale.ROOT, "%-20s", badge) + "]");
        System.out.println("精度 %.8s -> [" + String.format(Locale.ROOT, "%.8s", badge) + "]");

        section("format-to-flags");
        class Probe implements Formattable {
            int flags = -9;
            int width = -9;
            int precision = -9;

            @Override
            public void formatTo(Formatter formatter, int flags, int width, int precision) {
                this.flags = flags;
                this.width = width;
                this.precision = precision;
                formatter.format("%s", "probe");
            }
        }
        Probe plain = new Probe();
        String.format(Locale.ROOT, "%s", plain);
        System.out.println("plain flags=" + plain.flags + ", width=" + plain.width
                + ", precision=" + plain.precision);
        Probe upper = new Probe();
        String.format(Locale.ROOT, "%S", upper);
        System.out.println("%S 收到 UPPERCASE -> " + (upper.flags == FormattableFlags.UPPERCASE));
        Probe alt = new Probe();
        String.format(Locale.ROOT, "%#s", alt);
        System.out.println("%#s 收到 ALTERNATE -> " + (alt.flags == FormattableFlags.ALTERNATE));
        Probe left = new Probe();
        String.format(Locale.ROOT, "%-8.3s", left);
        System.out.println("%-8.3s 收到 flags=" + (left.flags == FormattableFlags.LEFT_JUSTIFY)
                + ", width=" + left.width + ", precision=" + left.precision);

        section("format-to-direct-call");
        Badge direct = new Badge("Huge Fruit, Inc.", "HUGE");
        Formatter formatter = new Formatter();
        direct.formatTo(formatter, 0, -1, -1);
        System.out.println("直接调用 formatTo 写入 Formatter -> " + formatter);
        try {
            direct.formatTo(null, 0, -1, -1);
        } catch (NullPointerException e) {
            System.out.println("formatter 传 null -> NullPointerException");
        }

        section("format-to-width-precision");
        // Formatter 把 width 与 precision 交给 Formattable.formatTo 自行应用
        Badge item = new Badge("Huge Fruit, Inc.", "HUGE");
        System.out.println("宽度 20、精度 8 -> [" + String.format(Locale.ROOT, "%20.8s", item) + "]");
        System.out.println("左对齐宽度 12、精度 8 -> [" + String.format(Locale.ROOT, "%-12.8s", item) + "]");
        System.out.println("宽度 5 小于内容 -> [" + String.format(Locale.ROOT, "%5s", item) + "]");
    }
}

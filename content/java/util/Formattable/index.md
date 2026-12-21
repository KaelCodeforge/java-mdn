---
title: Formattable
compat: java.util.Formattable
---

# Formattable

**`Formattable`** 是需要用 `Formatter` 的 `'s'` 转换说明符做自定义格式化时实现的接口，让对象自己控制被格式化后的输出。

```java
public interface Formattable
```

## 描述

任何类如果希望通过 `java.util.Formatter` 的 `'s'` 转换说明符执行**自定义格式化**，就必须实现 `Formattable` 接口。这个接口让实现类对任意对象的格式化拥有基本的控制权。

**`Formatter` 什么时候调用它。** 当 `%s`（以及大写的 `%S`）转换的实参实现了 `Formattable` 时，`Formatter` 不会直接使用对象的 `toString()`，而是调用它的 `formatTo(Formatter, int, int, int)` 方法，把格式说明符里解析出来的标志、宽度和精度一起传进去，由实现类决定如何拼接输出。没有实现 `Formattable` 的普通对象仍然走 `toString()`。

**标志、宽度与精度都由实现类解释。** `FormattableFlags` 定义了三个可以组合的标志：`LEFT_JUSTIFY`（左对齐，对应 `-`）、`UPPERCASE`（转大写，对应 `S`）、`ALTERNATE`（替代形式，对应 `#`）。`width` 是最小输出字符数，`precision` 是最大输出字符数，`-1` 表示不限制；`precision` 在 `width` 之前生效。`Formatter` 只负责把说明符翻译成这些参数，具体怎么应用由 `formatTo` 的实现负责，所以同一个格式说明符在不同实现上可能得到不同的结果。

**一个典型的实现。** 官方文档给的例子是一个 `StockName` 类，保存股票代码、公司全名和法文公司名。它的 `formatTo` 根据以下规则输出：如果 `formatter.locale()` 是法国，就选法文公司名；设置了 `ALTERNATE` 标志或 `precision` 小于 10 时改用股票代码；按 `precision` 截断（超出时保留前 `precision - 1` 个字符并以 `*` 结尾），再按 `width` 补齐空格（默认在左侧补，设置 `LEFT_JUSTIFY` 时在右侧补）。官方示例中的 `StockName` 类如下：

```java
import java.nio.CharBuffer;
import java.util.Formatter;
import java.util.Formattable;
import java.util.Locale;
import static java.util.FormattableFlags.*;

public class StockName implements Formattable {
    private String symbol, companyName, frenchCompanyName;

    public StockName(String symbol, String companyName,
                     String frenchCompanyName) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.frenchCompanyName = frenchCompanyName;
    }

    public void formatTo(Formatter fmt, int f, int width, int precision) {
        StringBuilder sb = new StringBuilder();

        // 决定使用哪种形式的名字
        String name = companyName;
        if (fmt.locale().equals(Locale.FRANCE))
            name = frenchCompanyName;
        boolean alternate = (f & ALTERNATE) == ALTERNATE;
        boolean usesymbol = alternate || (precision != -1 && precision < 10);
        String out = (usesymbol ? symbol : name);

        // 应用精度
        if (precision == -1 || out.length() < precision) {
            // 全部写出
            sb.append(out);
        } else {
            sb.append(out.substring(0, precision - 1)).append('*');
        }

        // 应用宽度和对齐方式
        int len = sb.length();
        if (len < width)
            for (int i = 0; i < width - len; i++)
                if ((f & LEFT_JUSTIFY) == LEFT_JUSTIFY)
                    sb.append(' ');
                else
                    sb.insert(0, ' ');

        fmt.format(sb.toString());
    }

    public String toString() {
        return String.format("%s - %s", symbol, companyName);
    }
}
```

配合 `Formatter` 使用上面这个类，各种格式串会得到如下输出：

```java
Formatter fmt = new Formatter();
StockName sn = new StockName("HUGE", "Huge Fruit, Inc.",
                             "Fruit Titanesque, Inc.");
fmt.format("%s", sn);                   //   -> "Huge Fruit, Inc."
fmt.format("%s", sn.toString());        //   -> "HUGE - Huge Fruit, Inc."
fmt.format("%#s", sn);                  //   -> "HUGE"
fmt.format("%-10.8s", sn);              //   -> "HUGE      "
fmt.format("%.12s", sn);                //   -> "Huge Fruit,*"
fmt.format(Locale.FRANCE, "%25s", sn);  //   -> "   Fruit Titanesque, Inc."
```

即：

| 格式 | 输出 |
|---|---|
| `"%s"` | `"Huge Fruit, Inc."` |
| `"%s"`（传入 `sn.toString()`） | `"HUGE - Huge Fruit, Inc."` |
| `"%#s"` | `"HUGE"` |
| `"%-10.8s"` | `"HUGE      "` |
| `"%.12s"` | `"Huge Fruit,*"` |
| `Locale.FRANCE` 下的 `"%25s"` | `"   Fruit Titanesque, Inc."` |

**线程安全是可选的。** `Formattable` 实现不保证对多线程访问安全；需要线程安全的实现类可以自行加上同步措施。

**空参数约定。** 除非另有说明，向本接口的任何方法传入 `null` 参数都会导致抛出 `NullPointerException`。

**成员。** 接口只有一个方法 [`formatTo`](formatTo/index.md)；标志常量在 [`FormattableFlags`](../FormattableFlags/index.md) 中定义。

## 示例

**实现 Formattable：按标志、宽度和精度控制 `%s` 的输出**

<!-- doctest java/util/Formattable/FormattableDemo.java#class-custom-format -->
```java
Badge badge = new Badge("Huge Fruit, Inc.", "HUGE");
System.out.println("默认 %s -> [" + String.format(Locale.ROOT, "%s", badge) + "]");
// => 默认 %s -> [Huge Fruit, Inc.]
System.out.println("大写 %S -> [" + String.format(Locale.ROOT, "%S", badge) + "]");
// => 大写 %S -> [HUGE FRUIT, INC.]
System.out.println("替代形式 %#s -> [" + String.format(Locale.ROOT, "%#s", badge) + "]");
// => 替代形式 %#s -> [HUGE]
System.out.println("右对齐 %20s -> [" + String.format(Locale.ROOT, "%20s", badge) + "]");
// => 右对齐 %20s -> [    Huge Fruit, Inc.]
System.out.println("左对齐 %-20s -> [" + String.format(Locale.ROOT, "%-20s", badge) + "]");
// => 左对齐 %-20s -> [Huge Fruit, Inc.    ]
System.out.println("精度 %.8s -> [" + String.format(Locale.ROOT, "%.8s", badge) + "]");
// => 精度 %.8s -> [Huge Fr*]
```
<!-- /doctest -->

**在 `formatTo` 里看到的标志、宽度与精度**

<!-- doctest java/util/Formattable/FormattableDemo.java#format-to-flags -->
```java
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
// => plain flags=0, width=-1, precision=-1
Probe upper = new Probe();
String.format(Locale.ROOT, "%S", upper);
System.out.println("%S 收到 UPPERCASE -> " + (upper.flags == FormattableFlags.UPPERCASE));
// => %S 收到 UPPERCASE -> true
Probe alt = new Probe();
String.format(Locale.ROOT, "%#s", alt);
System.out.println("%#s 收到 ALTERNATE -> " + (alt.flags == FormattableFlags.ALTERNATE));
// => %#s 收到 ALTERNATE -> true
Probe left = new Probe();
String.format(Locale.ROOT, "%-8.3s", left);
System.out.println("%-8.3s 收到 flags=" + (left.flags == FormattableFlags.LEFT_JUSTIFY)
        + ", width=" + left.width + ", precision=" + left.precision);
// => %-8.3s 收到 flags=true, width=8, precision=3
```
<!-- /doctest -->

{{Members java.util.Formattable}}

## 版本兼容性

{{Compat java.util.Formattable}}

{{MemberCompat java.util.Formattable}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`formatTo()`](formatTo/index.md) —— 唯一的方法，实现自定义格式化逻辑
- [`FormattableFlags`](../FormattableFlags/index.md) —— 传给 `formatTo` 的标志常量
- [`Formatter`](../Formatter/index.md) —— 调用 `formatTo` 的格式化器

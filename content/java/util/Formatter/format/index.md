---
title: format()
compat: java.util.Formatter#format
---

# format()

```java
public Formatter format(java.util.Locale locale, String format, Object[] arguments)
public Formatter format(String format, Object[] arguments)
```

## 描述

按格式字符串和参数生成格式化文本，并写入这个 `Formatter` 的输出目标。两个重载的区别只有一个：是否在本次调用中临时指定 `Locale`。

- `format(String, Object[])` 使用**构造这个 `Formatter` 时确定的区域**（见 {{Jref java.util.Formatter#locale}}）。
- `format(Locale, String, Object[])` 对本次调用使用指定的区域；`locale` 传 `null` 表示不应用本地化。这个参数**不会改变**构造时设置的区域，后续不带区域参数的 `format` 仍使用构造时的区域。

格式字符串的语法、转换符、标志、宽度、精度和参数索引见 [`Formatter` 类页](../index.md)。要点：格式字符串里的说明符按顺序引用参数，也可以用显式的 `1$`、`2$` 索引重排或重复引用参数；参数多于说明符时，多余参数会被忽略；参数的最大数量受 Java 数组最大维度的限制。格式化结果会追加到输出目标，多次调用 `format` 会依次累加，本次格式化的错误可能会留下部分输出。

## 参数

<dl class="api-list">
<dt><code>locale</code></dt>
<dd>本次格式化应用的区域设置。传 <code>null</code> 表示不应用本地化；不会改变 <code>Formatter</code> 构造时确定的区域。</dd>
<dt><code>format</code></dt>
<dd>格式字符串，语法见 <code>Formatter</code> 类页的格式字符串语法说明。</dd>
<dt><code>arguments</code></dt>
<dd>格式说明符引用的参数。参数多于格式说明符时多余参数被忽略；参数的最大数量受 Java 数组最大维度限制。说明符引用的参数不足时抛出 <code>MissingFormatArgumentException</code>。</dd>
</dl>

## 返回值

返回这个 `Formatter` 本身（`this`），也就是调用 `format` 的那个对象，方便链式调用，例如 `formatter.format("%d", 1).format(" %s", "x")`。判断身份时 `formatter.format(...) == formatter` 为 `true`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 格式字符串语法非法、格式说明符与参数不兼容、给定格式字符串的参数不足，或者其它非法条件；具体子类包括 `IllegalFormatConversionException`、`MissingFormatArgumentException`、`UnknownFormatConversionException`、`IllegalFormatWidthException`、`IllegalFormatPrecisionException`、`FormatFlagsConversionMismatchException` 等 | `IllegalFormatException` |
| 这个 `Formatter` 已经通过调用 `close()` 关闭 | `FormatterClosedException` |

## 示例

**基本格式化、返回自身、忽略多余参数**

<!-- doctest java/util/Formatter/FormatterJob074.java#format-basic -->
```java
StringBuilder formatSb = new StringBuilder();
Formatter formatFmt = new Formatter(formatSb, Locale.US);
Formatter returned = formatFmt.format("%s=%d", "n", 42);
System.out.println("输出 -> [" + formatSb + "]");
// => 输出 -> [n=42]
System.out.println("返回自身 -> " + (returned == formatFmt));
// => 返回自身 -> true
formatFmt.format(" 多余参数被忽略: %d", 1, 2, 3);
System.out.println("多余参数 -> [" + formatSb + "]");
// => 多余参数 -> [n=42 多余参数被忽略: 1]
```
<!-- /doctest -->

**带 `Locale` 的重载临时切换区域**

<!-- doctest java/util/Formatter/FormatterJob074.java#format-locale -->
```java
StringBuilder localeOut = new StringBuilder();
Formatter localeFormatFmt = new Formatter(localeOut, Locale.US);
localeFormatFmt.format(Locale.GERMANY, "小数=%.1f", 3.5);
System.out.println("指定区域输出 -> [" + localeOut + "]");
// => 指定区域输出 -> [小数=3,5]
System.out.println("构造时的 locale() 保持不变 -> " + localeFormatFmt.locale());
// => 构造时的 locale() 保持不变 -> en_US
localeFormatFmt.format(Locale.US, " | 千分位=%,d", 1234567);
System.out.println("切换区域继续格式化 -> [" + localeOut + "]");
// => 切换区域继续格式化 -> [小数=3,5 | 千分位=1,234,567]
```
<!-- /doctest -->

**标志、宽度与精度的组合**

<!-- doctest java/util/Formatter/FormatterJob074.java#format-flags-width -->
```java
StringBuilder flagsOut = new StringBuilder();
Formatter flagsFmt = new Formatter(flagsOut, Locale.US);
flagsFmt.format("|%5d|%-5d|%05d|%,d|", 42, 42, 42, 1234567);
System.out.println("宽度与标志 -> [" + flagsOut + "]");
// => 宽度与标志 -> [|   42|42   |00042|1,234,567|]
flagsOut.setLength(0);
flagsFmt.format("|%.3f|%8.2f|%,(.2f|", 2.71828, 3.1, -1234.5);
System.out.println("精度与负数括号 -> [" + flagsOut + "]");
// => 精度与负数括号 -> [|2.718|    3.10|(1,234.50)|]
```
<!-- /doctest -->

**非法格式字符串与关闭后的异常**

<!-- doctest java/util/Formatter/FormatterJob074.java#format-errors -->
```java
Formatter errorFmt = new Formatter(new StringBuilder(), Locale.US);
try {
    errorFmt.format("%d", "不是数字");
} catch (IllegalFormatException e) {
    System.out.println("类型不匹配 -> " + e.getClass().getSimpleName());
// => 类型不匹配 -> IllegalFormatConversionException
}
try {
    errorFmt.format("%d %d", 1);
} catch (IllegalFormatException e) {
    System.out.println("参数不足 -> " + e.getClass().getSimpleName());
// => 参数不足 -> MissingFormatArgumentException
}
try {
    errorFmt.format("%q", 1);
} catch (IllegalFormatException e) {
    System.out.println("未知转换符 -> " + e.getClass().getSimpleName());
// => 未知转换符 -> UnknownFormatConversionException
}
errorFmt.close();
try {
    errorFmt.format("x");
} catch (FormatterClosedException e) {
    System.out.println("关闭后 format -> " + e.getClass().getSimpleName());
// => 关闭后 format -> FormatterClosedException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Formatter#format-Locale-String-Object, java.util.Formatter#format-String-Object}}

## 参见

- {{Jref java.util.Formatter#locale}}：不带区域的 `format` 所使用的区域
- {{Jref java.util.Formatter#out}}：读取输出目标中的内容
- {{Jref java.util.Formatter#close}}：关闭后 `format` 抛异常
- [`Formatter`](../index.md)：这个类型的全部成员与完整格式规范

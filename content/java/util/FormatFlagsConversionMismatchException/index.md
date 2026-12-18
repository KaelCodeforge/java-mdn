---
title: FormatFlagsConversionMismatchException
compat: java.util.FormatFlagsConversionMismatchException
---

# FormatFlagsConversionMismatchException

**`FormatFlagsConversionMismatchException`** 是格式化器抛出的一种非受检异常：当格式说明符里的**转换符（conversion）与标志（flags）不兼容**时抛出。例如 `String.format("%+s", "abc")` 把只适用于数值类转换的 `+` 标志配给了字符串转换符 `s`。

## 描述

当某个转换符和标志不兼容时，格式化器抛出这个非受检（unchecked）异常。异常对象保存两部分信息：不兼容的标志（`getFlags()`）和与之冲突的转换符（`getConversion()`），`getMessage()` 会把它们拼成可读的诊断消息。

规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的标志字符串为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`FormatFlagsConversionMismatchException(...)`](FormatFlagsConversionMismatchException/index.md) | 用不兼容的标志和转换符构造异常 |
| [`getFlags()`](getFlags/index.md) | 返回不兼容的标志字符串 |
| [`getConversion()`](getConversion/index.md) | 返回不兼容的转换符 |
| [`getMessage()`](getMessage/index.md) | 返回 `Conversion = ..., Flags = ...` 形式的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。容易与它混淆的兄弟异常有 `IllegalFormatFlagsException`（标志本身非法或互相冲突，与转换符无关）和 `IllegalFormatConversionException`（参数类型与转换符不匹配）。

常见的触发组合：`%+s`、`%0s`、`%#s`、`%,s`、`%#d`、`%+x`、`%+o` 等，对应把 `+`、`0`、`#`、`,` 这些标志用在了不支持它们的转换符上；合法组合如 `%+d`、`%#x`、`%,d` 则正常格式化。

```java
public class FormatFlagsConversionMismatchException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取标志、转换符与消息：

<!-- doctest java/util/FormatFlagsConversionMismatchException/FormatFlagsBasics.java#FormatFlagsConversionMismatchException-class -->
```java
try {
    String.format("%+s", "abc");
} catch (FormatFlagsConversionMismatchException ex) {
    System.out.println("String.format(\"%+s\", \"abc\") 抛: " + ex.getClass().getName());
// => String.format("%+s", "abc") 抛: java.util.FormatFlagsConversionMismatchException
    System.out.println("getFlags: " + ex.getFlags() + "，getConversion: " + ex.getConversion());
// => getFlags: +，getConversion: s
    System.out.println("getMessage: " + ex.getMessage());
// => getMessage: Conversion = s, Flags = +
}
try {
    String.format("%#d", 42);
} catch (FormatFlagsConversionMismatchException ex) {
    System.out.println("String.format(\"%#d\", 42) 抛: " + ex.getMessage());
// => String.format("%#d", 42) 抛: Conversion = d, Flags = #
}
FormatFlagsConversionMismatchException sample = new FormatFlagsConversionMismatchException("#", 'd');
System.out.println("是 RuntimeException 子类（非受检）: " + (sample instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
System.out.println("是 IllegalFormatException 子类: " + (sample instanceof IllegalFormatException));
// => 是 IllegalFormatException 子类: true
```
<!-- /doctest -->

`%+s` 的异常携带标志 `+` 与转换符 `s`，消息为 `Conversion = s, Flags = +`；`%#d` 的异常携带标志 `#` 与转换符 `d`。由于它是非受检异常，不强制捕获，但捕获后可以据 `getFlags()` / `getConversion()` 给出更精确的错误提示。

{{Members java.util.FormatFlagsConversionMismatchException}}

## 版本兼容性

{{Compat java.util.FormatFlagsConversionMismatchException}}

{{MemberCompat java.util.FormatFlagsConversionMismatchException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`IllegalFormatFlagsException`](../IllegalFormatFlagsException/index.md) —— 标志非法或互相冲突时的兄弟异常
- [`IllegalFormatConversionException`](../IllegalFormatConversionException/index.md) —— 参数类型与转换符不匹配时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

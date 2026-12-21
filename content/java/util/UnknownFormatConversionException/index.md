---
title: UnknownFormatConversionException
compat: java.util.UnknownFormatConversionException
---

# UnknownFormatConversionException

**`UnknownFormatConversionException`** 是格式化器抛出的一种非受检异常：格式说明符里给了**不认识的转换符**时抛出。例如 `String.format("%q", "x")` 中的 `q` 不是合法的转换符。

## 描述

官方定义：当给出未知的转换符时，抛出的非受检（unchecked）异常。也就是说，当格式说明符的转换符不在格式化器支持的范围内时，抛出这个异常。常见触发方式：

- 使用了未定义的转换字符，如 `%q`，异常携带的转换符为 `q`；
- 说明符被截断或写错，转换符位置落到了别的字符上，如 `%5` 会把 `5` 当作转换符，异常携带的转换符为 `5`；
- 日期时间转换符后缀非法，如 `%tq`，异常携带的转换符为两字符的 `tq`。

异常对象保存不被识别的转换符字符串，可以从 `getConversion()` 读取；`getMessage()` 把它拼成 `Conversion = '<转换符>'` 形式的诊断消息。规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的转换符为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`UnknownFormatConversionException(...)`](UnknownFormatConversionException/index.md) | 用未知转换符构造异常 |
| [`getConversion()`](getConversion/index.md) | 返回未知转换符 |
| [`getMessage()`](getMessage/index.md) | 返回 `Conversion = '<转换符>'` 形式的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class UnknownFormatConversionException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取转换符与消息：

<!-- doctest java/util/UnknownFormatConversionException/UnknownFormatConversionBasics.java#UnknownFormatConversionException-class -->
```java
try {
    String.format("%q", "x");
} catch (UnknownFormatConversionException ex) {
    System.out.println("String.format(\"%q\", \"x\") 抛: " + ex.getClass().getName());
// => String.format("%q", "x") 抛: java.util.UnknownFormatConversionException
    System.out.println("getConversion: " + ex.getConversion());
// => getConversion: q
    System.out.println("getMessage: " + ex.getMessage());
// => getMessage: Conversion = 'q'
}
try {
    String.format("%5");
} catch (UnknownFormatConversionException ex) {
    System.out.println("String.format(\"%5\") 抛: " + ex.getMessage());
// => String.format("%5") 抛: Conversion = '5'
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new UnknownFormatConversionException("q") instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
System.out.println("是 IllegalFormatException 子类: " + (new UnknownFormatConversionException("q") instanceof IllegalFormatException));
// => 是 IllegalFormatException 子类: true
```
<!-- /doctest -->

`%q` 的异常携带转换符 `q`，消息为 `Conversion = 'q'`；`%5` 这种截断的说明符把 `5` 报告为未知转换符。

{{Members java.util.UnknownFormatConversionException}}

## 版本兼容性

{{Compat java.util.UnknownFormatConversionException}}

{{MemberCompat java.util.UnknownFormatConversionException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`FormatFlagsConversionMismatchException`](../FormatFlagsConversionMismatchException/index.md) —— 标志与转换符不兼容时的兄弟异常
- [`IllegalFormatConversionException`](../IllegalFormatConversionException/index.md) —— 参数类型与转换符不匹配时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

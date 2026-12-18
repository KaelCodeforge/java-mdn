---
title: IllegalFormatConversionException
compat: java.util.IllegalFormatConversionException
---

# IllegalFormatConversionException

**`IllegalFormatConversionException`** 是格式化器抛出的一种非受检异常：当格式说明符对应的**参数类型与转换符不兼容**时抛出。例如 `String.format("%d", "abc")` 用只接受整数类型的 `%d` 去格式化一个 `String`。

## 描述

当与格式说明符对应的参数类型不兼容时，格式化器抛出这个非受检（unchecked）异常。异常对象保存两部分信息：不兼容的转换符（`getConversion()`）和参数的实际类（`getArgumentClass()`）。

规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的参数类为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`IllegalFormatConversionException(...)`](IllegalFormatConversionException/index.md) | 用不兼容的转换符和参数的类构造异常 |
| [`getConversion()`](getConversion/index.md) | 返回不适用于该参数的转换符 |
| [`getArgumentClass()`](getArgumentClass/index.md) | 返回不匹配参数的实际 `Class` |
| [`getMessage()`](getMessage/index.md) | 返回 `转换符 != 参数类名` 形式的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

常见触发方式：`%d` 配 `String` 或 `Double`，`%f` 配 `Integer`，`%c` 配 `String` 等。格式化器不会自动把参数转换成转换符要求的类型，需要先自行转换，或者改用与参数类型匹配的转换符（如用 `%s` 输出任意对象）。

```java
public class IllegalFormatConversionException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取转换符、参数类型与消息：

<!-- doctest java/util/IllegalFormatConversionException/IllegalFormatConversionBasics.java#IllegalFormatConversionException-class -->
```java
try {
    String.format("%d", "abc");
} catch (IllegalFormatConversionException ex) {
    System.out.println("String.format(\"%d\", \"abc\") 抛: " + ex.getClass().getName());
// => String.format("%d", "abc") 抛: java.util.IllegalFormatConversionException
    System.out.println("conversion=" + ex.getConversion() + "，argumentClass=" + ex.getArgumentClass().getName());
// => conversion=d，argumentClass=java.lang.String
    System.out.println("message=" + ex.getMessage());
// => message=d != java.lang.String
}
try {
    String.format("%f", 42);
} catch (IllegalFormatConversionException ex) {
    System.out.println("String.format(\"%f\", 42) 抛: " + ex.getMessage());
// => String.format("%f", 42) 抛: f != java.lang.Integer
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatConversionException('d', String.class) instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
```
<!-- /doctest -->

`%d` 配字符串时异常携带转换符 `d` 和参数类 `java.lang.String`，消息为 `d != java.lang.String`；`%f` 配自动装箱后的 `Integer` 时消息为 `f != java.lang.Integer`。由于它是非受检异常，不强制捕获，但捕获后可以据 `getConversion()` / `getArgumentClass()` 定位是哪个格式说明符和哪个参数出了问题。

{{Members java.util.IllegalFormatConversionException}}

## 版本兼容性

{{Compat java.util.IllegalFormatConversionException}}

{{MemberCompat java.util.IllegalFormatConversionException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`FormatFlagsConversionMismatchException`](../FormatFlagsConversionMismatchException/index.md) —— 标志与转换符不兼容时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

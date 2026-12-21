---
title: IllegalFormatWidthException
compat: java.util.IllegalFormatWidthException
---

# IllegalFormatWidthException

**`IllegalFormatWidthException`** 是格式化器抛出的一种非受检异常：当格式说明符的**宽度非法**时抛出，例如宽度是 `-1` 以外的负数、宽度值溢出，或者转换符不接受宽度（如 `%n`）。

## 描述

当格式宽度是除 `-1` 以外的负值，或者在其它方面不受支持时，抛出这个非受检（unchecked）异常。异常对象保存宽度值，可通过 `getWidth()` 读取（类型为 `int`）；`getMessage()` 返回该宽度值的十进制字符串。

常见触发方式：给不接受宽度的转换符写宽度，如 `String.format("%10n")`；或者写一个超出 `int` 范围的宽度，例如 `String.format("%2147483648d", 1)`，解析时溢出为负的 `-2147483648`，同样触发本异常。构造器本身不校验宽度正负，直接构造时传什么值就保存什么值。

| 成员 | 作用 |
|---|---|
| [`IllegalFormatWidthException(...)`](IllegalFormatWidthException/index.md) | 用指定的宽度值构造异常 |
| [`getWidth()`](getWidth/index.md) | 返回不合法的宽度值 |
| [`getMessage()`](getMessage/index.md) | 返回宽度值的十进制字符串 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class IllegalFormatWidthException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取宽度与消息：

<!-- doctest java/util/IllegalFormatWidthException/IllegalFormatWidthBasics.java#IllegalFormatWidthException-class -->
```java
try {
    String.format("%10n");
} catch (IllegalFormatWidthException ex) {
    System.out.println("String.format(\"%10n\") 抛: " + ex.getClass().getName());
// => String.format("%10n") 抛: java.util.IllegalFormatWidthException
    System.out.println("width=" + ex.getWidth() + "，message=" + ex.getMessage());
// => width=10，message=10
}
try {
    String.format("%2147483648d", 1);
} catch (IllegalFormatWidthException ex) {
    System.out.println("溢出宽度解析为 " + ex.getWidth() + "，message=" + ex.getMessage());
// => 是 RuntimeException 子类（非受检）: true
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatWidthException(10) instanceof RuntimeException));
```
<!-- /doctest -->

`%n` 带宽度 `10` 时异常携带 `10`；溢出宽度则被解析为 `-2147483648`，消息与 `getWidth()` 一致。

{{Members java.util.IllegalFormatWidthException}}

## 版本兼容性

{{Compat java.util.IllegalFormatWidthException}}

{{MemberCompat java.util.IllegalFormatWidthException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`IllegalFormatPrecisionException`](../IllegalFormatPrecisionException/index.md) —— 精度非法时的兄弟异常
- [`IllegalFormatFlagsException`](../IllegalFormatFlagsException/index.md) —— 标志组合非法时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

---
title: IllegalFormatPrecisionException
compat: java.util.IllegalFormatPrecisionException
---

# IllegalFormatPrecisionException

**`IllegalFormatPrecisionException`** 是格式化器抛出的一种非受检异常：当格式说明符的**精度非法**时抛出，例如精度是 `-1` 以外的负数、转换符不支持精度（如 `%d`、`%c`、`%n`），或者该精度值本身不被支持。

## 描述

官方定义：当精度是一个除 `-1` 以外的负值、转换符不支持精度，或者该精度值在其他方面不受支持时，抛出这个非受检（unchecked）异常。换言之，当格式说明符包含无效或不受支持的精度时，格式化器抛出它。异常对象保存精度值，可通过 `getPrecision()` 读取（类型为 `int`）；`getMessage()` 返回该精度值的十进制字符串。

常见触发方式：给不接收精度的转换符写精度，如 `String.format("%.2d", 1)`、`String.format("%.2c", 'c')`、`String.format("%.2n")`。规范中“精度是 `-1` 以外的负数”这一条在通过格式串解析时不会出现（格式串里的精度只解析非负数字），但从格式化器内部或其他入口构造异常时仍可能以负值出现；构造器本身不校验取值。

| 成员 | 作用 |
|---|---|
| [`IllegalFormatPrecisionException(...)`](IllegalFormatPrecisionException/index.md) | 用指定的精度值构造异常 |
| [`getPrecision()`](getPrecision/index.md) | 返回不合法的精度值 |
| [`getMessage()`](getMessage/index.md) | 返回精度值的十进制字符串 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class IllegalFormatPrecisionException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取精度与消息：

<!-- doctest java/util/IllegalFormatPrecisionException/IllegalFormatPrecisionBasics.java#IllegalFormatPrecisionException-class -->
```java
try {
    String.format("%.2d", 1);
} catch (IllegalFormatPrecisionException ex) {
    System.out.println("String.format(\"%.2d\", 1) 抛: " + ex.getClass().getName());
// => String.format("%.2d", 1) 抛: java.util.IllegalFormatPrecisionException
    System.out.println("precision=" + ex.getPrecision() + "，message=" + ex.getMessage());
// => precision=2，message=2
}
try {
    String.format("%.2n");
} catch (IllegalFormatPrecisionException ex) {
    System.out.println("%n 带精度抛 message=" + ex.getMessage());
// => %n 带精度抛 message=2
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatPrecisionException(2) instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
```
<!-- /doctest -->

`%d` 与 `%n` 都不支持精度，异常携带的数字就是格式说明符里写的精度，消息也是同一个数字的字符串形式。

{{Members java.util.IllegalFormatPrecisionException}}

## 版本兼容性

{{Compat java.util.IllegalFormatPrecisionException}}

{{MemberCompat java.util.IllegalFormatPrecisionException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`IllegalFormatWidthException`](../IllegalFormatWidthException/index.md) —— 宽度非法时的兄弟异常
- [`IllegalFormatFlagsException`](../IllegalFormatFlagsException/index.md) —— 标志组合非法时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

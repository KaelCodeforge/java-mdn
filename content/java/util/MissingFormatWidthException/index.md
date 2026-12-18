---
title: MissingFormatWidthException
compat: java.util.MissingFormatWidthException
---

# MissingFormatWidthException

**`MissingFormatWidthException`** 是格式化器抛出的一种非受检异常：格式说明符里使用了**需要指定宽度**的标志，却没有给出宽度时抛出。例如 `String.format("%-d", 5)` 用了左对齐标志 `-` 却没有写宽度。

## 描述

当格式说明符缺少必需的宽度时，格式化器抛出这个非受检（unchecked）异常。典型触发场景：

- `-` 左对齐标志用于常规、字符、日期时间或百分号转换符时必须带宽度，如 `%-5d`、`%-5s` 合法，`%-d`、`%-s` 非法；
- `0` 零填充标志用于数值类转换符时必须带宽度，如 `%05d` 合法，`%0d` 非法。

异常对象保存整个不含宽度的格式说明符（例如 `%-d`），可以从 `getFormatSpecifier()` 读取；`getMessage()` 也返回同一个字符串。规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的格式说明符为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`MissingFormatWidthException(...)`](MissingFormatWidthException/index.md) | 用缺少宽度的格式说明符构造异常 |
| [`getFormatSpecifier()`](getFormatSpecifier/index.md) | 返回缺少宽度的格式说明符 |
| [`getMessage()`](getMessage/index.md) | 返回与格式说明符相同的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class MissingFormatWidthException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，异常携带整个缺少宽度的格式说明符：

<!-- doctest java/util/MissingFormatWidthException/MissingFormatWidthExceptionBasics.java#MissingFormatWidthException-class -->
```java
try {
    String.format("%-d", 5);
} catch (MissingFormatWidthException ex) {
    System.out.println("String.format(\"%-d\", 5) 抛: " + ex.getClass().getName());
// => String.format("%-d", 5) 抛: java.util.MissingFormatWidthException
    System.out.println("getFormatSpecifier: " + ex.getFormatSpecifier());
// => getFormatSpecifier: %-d
    System.out.println("getMessage: " + ex.getMessage());
// => getMessage: %-d
}
try {
    String.format("%0d", 5);
} catch (MissingFormatWidthException ex) {
    System.out.println("String.format(\"%0d\", 5) 抛: " + ex.getMessage());
// => String.format("%0d", 5) 抛: %0d
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new MissingFormatWidthException("%-d") instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
System.out.println("是 IllegalFormatException 子类: " + (new MissingFormatWidthException("%-d") instanceof IllegalFormatException));
// => 是 IllegalFormatException 子类: true
```
<!-- /doctest -->

`%-d` 与 `%0d` 都没有写宽度，分别被格式化器拒绝并抛出本异常；异常对象中的格式说明符就是引发问题的完整说明符。

{{Members java.util.MissingFormatWidthException}}

## 版本兼容性

{{Compat java.util.MissingFormatWidthException}}

{{MemberCompat java.util.MissingFormatWidthException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`MissingFormatArgumentException`](../MissingFormatArgumentException/index.md) —— 格式说明符没有对应参数时的兄弟异常
- [`FormatFlagsConversionMismatchException`](../FormatFlagsConversionMismatchException/index.md) —— 标志与转换符不兼容时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

---
title: UnknownFormatFlagsException
compat: java.util.UnknownFormatFlagsException
---

# UnknownFormatFlagsException

**`UnknownFormatFlagsException`** 是格式化器抛出的一种非受检异常：格式说明符里出现了**未知的标志**时抛出。异常对象保存包含未知标志的那组标志字符串。

## 描述

官方定义：当给出未知的标志时，抛出的非受检（unchecked）异常。也就是说，当格式说明符给出了格式化器不认识的标志字符时，抛出这个异常。格式说明符只允许使用明确定义的标志 `-`、`#`、`+`、空格、`0`、`,`、`(`、`<`；按格式化规范的约定，任何既未定义为转换符、日期时间后缀、也未被定义为标志的字符都是非法的，保留给未来的扩展，用在格式串里会导致 `UnknownFormatConversionException` 或 `UnknownFormatFlagsException`。

异常对象保存包含未知标志的标志集合，可以从 `getFlags()` 读取；`getMessage()` 返回 `Flags = <标志>` 形式的诊断消息。规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的标志字符串为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`UnknownFormatFlagsException(...)`](UnknownFormatFlagsException/index.md) | 用包含未知标志的标志字符串构造异常 |
| [`getFlags()`](getFlags/index.md) | 返回包含未知标志的标志集合 |
| [`getMessage()`](getMessage/index.md) | 返回 `Flags = <标志>` 形式的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class UnknownFormatFlagsException extends java.util.IllegalFormatException
```

## 示例

直接构造异常并读取标志与消息：

<!-- doctest java/util/UnknownFormatFlagsException/UnknownFormatFlagsBasics.java#UnknownFormatFlagsException-class -->
```java
UnknownFormatFlagsException sample = new UnknownFormatFlagsException("!");
System.out.println("异常类: " + sample.getClass().getName());
// => 异常类: java.util.UnknownFormatFlagsException
System.out.println("getFlags: [" + sample.getFlags() + "]，getMessage: " + sample.getMessage());
// => getFlags: [!]，getMessage: Flags = !
System.out.println("是 RuntimeException 子类（非受检）: " + (sample instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
System.out.println("是 IllegalFormatException 子类: " + (sample instanceof IllegalFormatException));
// => 是 IllegalFormatException 子类: true
```
<!-- /doctest -->

异常携带的标志字符串 `!` 由 `getFlags()` 原样返回，`getMessage()` 给出 `Flags = !`。

{{Members java.util.UnknownFormatFlagsException}}

## 版本兼容性

{{Compat java.util.UnknownFormatFlagsException}}

{{MemberCompat java.util.UnknownFormatFlagsException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`IllegalFormatFlagsException`](../IllegalFormatFlagsException/index.md) —— 已知标志之间互相冲突时的兄弟异常
- [`FormatFlagsConversionMismatchException`](../FormatFlagsConversionMismatchException/index.md) —— 标志与转换符不兼容时的兄弟异常
- [`UnknownFormatConversionException`](../UnknownFormatConversionException/index.md) —— 未知转换符时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

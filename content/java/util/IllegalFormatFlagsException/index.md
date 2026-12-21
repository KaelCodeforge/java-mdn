---
title: IllegalFormatFlagsException
compat: java.util.IllegalFormatFlagsException
---

# IllegalFormatFlagsException

**`IllegalFormatFlagsException`** 是格式化器抛出的一种非受检异常：当格式说明符里给出**非法的标志组合**时抛出。例如 `String.format("%+ d", 1)` 同时使用 `'+'` 和空格标志，`String.format("%-05d", 1)` 同时使用 `'-'` 和 `'0'` 标志。

## 描述

当给出非法的标志组合时，抛出这个非受检（unchecked）异常；格式化器在格式说明符包含彼此冲突的格式标志时就会触发它。按 `Formatter` 的规范，`'+'` 与 `' '` 不能同时出现，`'-'` 与 `'0'` 也不能同时出现；此外，不接收任何标志的转换符（如 `%n`）只要带上标志就会触发本异常。异常对象保存完整的标志集合，可通过 `getFlags()` 读取，诊断消息则是 `Flags = '<标志>'` 的形式。

规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的标志字符串为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`IllegalFormatFlagsException(...)`](IllegalFormatFlagsException/index.md) | 用包含非法组合的标志集合构造异常 |
| [`getFlags()`](getFlags/index.md) | 返回包含非法组合的标志集合字符串 |
| [`getMessage()`](getMessage/index.md) | 返回 `Flags = '<标志>'` 形式的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class IllegalFormatFlagsException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取标志集合与消息：

<!-- doctest java/util/IllegalFormatFlagsException/IllegalFormatFlagsBasics.java#IllegalFormatFlagsException-class -->
```java
try {
    String.format("%+ d", 1);
} catch (IllegalFormatFlagsException ex) {
    System.out.println("String.format(\"%+ d\", 1) 抛: " + ex.getClass().getName());
// => String.format("%+ d", 1) 抛: java.util.IllegalFormatFlagsException
    System.out.println("flags=" + ex.getFlags() + "，message=" + ex.getMessage());
// => flags=+ ，message=Flags = '+ '
}
try {
    String.format("%-05d", 1);
} catch (IllegalFormatFlagsException ex) {
    System.out.println("'-' 与 '0' 同用 flags=" + ex.getFlags() + "，message=" + ex.getMessage());
// => '-' 与 '0' 同用 flags=-0，message=Flags = '-0'
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new IllegalFormatFlagsException("+ ") instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
```
<!-- /doctest -->

两者同时出现时异常携带的标志就是格式说明符里写出的标志，消息为 `Flags = '+ '`；`%n` 带标志的处理相同。

{{Members java.util.IllegalFormatFlagsException}}

## 版本兼容性

{{Compat java.util.IllegalFormatFlagsException}}

{{MemberCompat java.util.IllegalFormatFlagsException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`IllegalFormatWidthException`](../IllegalFormatWidthException/index.md) —— 宽度非法时的兄弟异常
- [`IllegalFormatPrecisionException`](../IllegalFormatPrecisionException/index.md) —— 精度非法时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

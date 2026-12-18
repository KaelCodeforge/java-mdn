---
title: MissingFormatArgumentException
compat: java.util.MissingFormatArgumentException
---

# MissingFormatArgumentException

**`MissingFormatArgumentException`** 是格式化器抛出的一种非受检异常：当格式说明符**找不到对应的参数**时抛出，包括参数个数不够，以及参数索引指向了不存在的参数。

## 描述

当格式串中存在没有对应参数的格式说明符，或者参数索引指向不存在的参数时，格式化器抛出这个非受检（unchecked）异常。例如 `String.format("%s %s", "a")` 的第二个 `%s` 没有参数，`String.format("%2$s", "a")` 的 `%2$s` 指向了不存在的第 2 个参数。

异常对象保存未被匹配的格式说明符，可通过 `getFormatSpecifier()` 读取；`getMessage()` 返回 `Format specifier '<说明符>'` 形式的诊断消息。

规范特别说明：除非另有说明，向本类的任何方法或构造器传入 `null` 参数，都会导致 `NullPointerException`。实现中，传给构造器的格式说明符为 `null` 时会立刻抛出 `NullPointerException`。

| 成员 | 作用 |
|---|---|
| [`MissingFormatArgumentException(...)`](MissingFormatArgumentException/index.md) | 用未被匹配的格式说明符构造异常 |
| [`getFormatSpecifier()`](getFormatSpecifier/index.md) | 返回没有对应参数的格式说明符 |
| [`getMessage()`](getMessage/index.md) | 返回 `Format specifier '<说明符>'` 形式的诊断消息 |

它继承自 `IllegalFormatException`，因此也是 `RuntimeException` 的子类（非受检），调用 `String.format`、`Formatter`、`printf` 时不需要声明 `throws`。

```java
public class MissingFormatArgumentException extends java.util.IllegalFormatException
```

## 示例

被 `String.format` 直接抛出时，可以捕获它并读取缺失的格式说明符与消息：

<!-- doctest java/util/MissingFormatArgumentException/MissingFormatArgumentBasics.java#MissingFormatArgumentException-class -->
```java
try {
    String.format("%s %s", "a");
} catch (MissingFormatArgumentException ex) {
    System.out.println("String.format(\"%s %s\", \"a\") 抛: " + ex.getClass().getName());
// => String.format("%s %s", "a") 抛: java.util.MissingFormatArgumentException
    System.out.println("formatSpecifier=" + ex.getFormatSpecifier() + "，message=" + ex.getMessage());
// => formatSpecifier=%s，message=Format specifier '%s'
}
try {
    String.format("%2$s", "a");
} catch (MissingFormatArgumentException ex) {
    System.out.println("参数索引越界 formatSpecifier=" + ex.getFormatSpecifier() + "，message=" + ex.getMessage());
// => 参数索引越界 formatSpecifier=%2$s，message=Format specifier '%2$s'
}
System.out.println("是 RuntimeException 子类（非受检）: " + (new MissingFormatArgumentException("%s") instanceof RuntimeException));
// => 是 RuntimeException 子类（非受检）: true
```
<!-- /doctest -->

参数不够时异常携带第二个 `%s`，索引越界时携带完整的 `%2$s`；消息里会把说明符放进单引号之间。

{{Members java.util.MissingFormatArgumentException}}

## 版本兼容性

{{Compat java.util.MissingFormatArgumentException}}

{{MemberCompat java.util.MissingFormatArgumentException}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`IllegalFormatException`](../IllegalFormatException/index.md) —— 本类继承的公共父类
- [`IllegalFormatConversionException`](../IllegalFormatConversionException/index.md) —— 参数类型与转换符不兼容时的兄弟异常
- [`Formatter`](../Formatter/index.md) —— 实际抛出本异常的格式化器

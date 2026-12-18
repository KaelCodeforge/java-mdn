---
title: lineSeparator()
compat: java.lang.System#lineSeparator
---

# lineSeparator()

```java
public static String lineSeparator()
```

## 描述

`System` 的 **`lineSeparator()`** 返回与系统相关的行分隔符字符串。它始终返回同一个值：系统属性 `line.separator` 的**初始值**。在 UNIX 系统上返回 `"\n"`；在 Microsoft Windows 系统上返回 `"\r\n"`。

即使之后通过 `System.setProperty` 修改了 `line.separator` 属性，`lineSeparator()` 的返回值也不会改变，因为它在内部保存的是该属性的初始值。

## 返回值

返回 `String`：系统相关的行分隔符字符串；在同一虚拟机中每次调用都返回同一个值。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#lineSeparator-basic -->
```java
String separator = System.lineSeparator();
System.out.println("与初始 line.separator 属性相同 -> "
        + separator.equals(System.getProperty("line.separator")));
// => 与初始 line.separator 属性相同 -> true
System.out.println("是 \\n 或 \\r\\n 之一 -> " + (separator.equals("\n") || separator.equals("\r\n")));
// => 是 \n 或 \r\n 之一 -> true
String savedSeparator = System.getProperty("line.separator");
try {
    System.setProperty("line.separator", "X");
    System.out.println("修改属性后 lineSeparator 仍返回初始值 -> "
            + System.lineSeparator().equals(separator));
// => 修改属性后 lineSeparator 仍返回初始值 -> true
} finally {
    System.setProperty("line.separator", savedSeparator);
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#lineSeparator}}

## 参见

- {{Jref java.lang.System#getProperty-String}}：读取系统属性（包括 `line.separator` 的当前值）
- {{Jref java.lang.System#getProperties}}：获取全部系统属性
- [`System`](../index.md)：这个类型的全部成员

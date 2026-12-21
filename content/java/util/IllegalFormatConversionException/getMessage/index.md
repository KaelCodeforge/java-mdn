---
title: getMessage()
compat: java.util.IllegalFormatConversionException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

按照 `Throwable.getMessage()` 的约定，返回此 throwable 的详细消息字符串。`IllegalFormatConversionException` 重写了 `getMessage()`：把不兼容的转换符和参数类型名按 `<转换符> != <参数类型名>` 的格式拼在一起。

实现等价于 `String.format("%c != %s", c, arg.getName())`，其中 `c` 是转换符，`arg.getName()` 是参数类的名称（`Class.getName()` 的结果）。例如 `'d'` 配上 `String.class` 时，消息为 `d != java.lang.String`。

## 返回值

返回非 `null` 的 `String`，格式为 `<转换符> != <参数类名>`（`Throwable.getMessage()` 的一般契约允许详细消息为 `null`，但本类的实现总会生成非 `null` 的消息）。类名取自 `Class.getName()`：普通类显示为 `java.lang.Integer` 这类全限定名，数组类型则显示为 `[I`、`[Ljava.lang.String;` 这样的虚拟机内部名称。每次调用都会重新生成消息字符串；它只用于展示，不包含堆栈信息。

## 示例

<!-- doctest java/util/IllegalFormatConversionException/IllegalFormatConversionBasics.java#getMessage -->
```java
System.out.println(new IllegalFormatConversionException('d', String.class).getMessage());
// => d != java.lang.String
System.out.println("格式是 <转换符> != <类型名>: " + new IllegalFormatConversionException('c', Integer.class).getMessage().equals("c != java.lang.Integer"));
// => 格式是 <转换符> != <类型名>: true
try {
    String.format("%d", "abc");
} catch (IllegalFormatConversionException ex) {
    System.out.println("抛出时的 getMessage(): " + ex.getMessage());
// => 抛出时的 getMessage(): d != java.lang.String
}
try {
    String.format("%d", new int[] {1, 2});
} catch (IllegalFormatConversionException ex) {
    System.out.println("数组参数的 getMessage(): " + ex.getMessage());
// => 数组参数的 getMessage(): d != [I
}
```
<!-- /doctest -->

无论直接构造还是由 `String.format` 抛出，消息都是「转换符 + 空格 + `!=` + 空格 + 参数类名」；数组参数显示为 `[I`。

## 版本兼容性

{{Compat java.util.IllegalFormatConversionException#getMessage}}

## 参见

- {{Jref java.util.IllegalFormatConversionException#getConversion}} —— 消息里的转换符来源
- {{Jref java.util.IllegalFormatConversionException#getArgumentClass}} —— 消息里的参数类型来源
- [`IllegalFormatConversionException`](../index.md) —— 这个类型的全部成员

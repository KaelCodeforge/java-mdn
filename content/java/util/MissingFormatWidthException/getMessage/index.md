---
title: getMessage()
compat: java.util.MissingFormatWidthException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

返回此异常的详细消息：缺少宽度的格式说明符本身。

官方 javadoc（继承自 `Throwable`）的通用约定是：返回此 throwable 的详细消息字符串；对应 `@return` 为「此 `Throwable` 实例的详细消息字符串」，并且**可能为 `null`**。本类重写了该方法，始终返回非 `null` 的详细消息。

实现直接返回构造时传入的格式说明符字符串，所以 `getMessage()` 与 `getFormatSpecifier()` 结果完全一致，例如 `%-d`，不会额外拼接 `Format specifier '...'` 之类的文本。

## 返回值

返回类型为 `String`，非 `null`；内容就是格式说明符本身（例如 `%-b`），返回的是构造时传入的同一个字符串引用。每次调用结果相同。`Throwable.getMessage()` 的通用约定是返回值可能为 `null`，本类的重写实现不会返回 `null`。

## 示例

<!-- doctest java/util/MissingFormatWidthException/MissingFormatWidthExceptionBasics.java#getMessage -->
```java
MissingFormatWidthException msgEx = new MissingFormatWidthException("%-5d");
System.out.println("getMessage(): " + msgEx.getMessage());
// => getMessage(): %-5d
System.out.println("getMessage 与 getFormatSpecifier 相同: " + (msgEx.getMessage() == msgEx.getFormatSpecifier()));
// => getMessage 与 getFormatSpecifier 相同: true
try {
    String.format("%-b", true);
} catch (MissingFormatWidthException ex) {
    System.out.println("真实异常的 getMessage(): " + ex.getMessage());
// => 真实异常的 getMessage(): %-b
}
```
<!-- /doctest -->

`getMessage()` 返回的引用与 `getFormatSpecifier()` 完全相同；格式化器抛出异常时，消息就是完整的说明符文本 `%-b`。

## 版本兼容性

{{Compat java.util.MissingFormatWidthException#getMessage}}

## 参见

- {{Jref java.util.MissingFormatWidthException#getFormatSpecifier}} —— 读取格式说明符
- {{Jref java.util.MissingFormatWidthException#MissingFormatWidthException}} —— 构造时传入格式说明符
- [`MissingFormatWidthException`](../index.md) —— 这个类型的全部成员

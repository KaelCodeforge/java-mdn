---
title: getFormatSpecifier()
compat: java.util.MissingFormatWidthException#getFormatSpecifier
---

# getFormatSpecifier()

```java
public String getFormatSpecifier()
```

## 描述

返回引发本次异常的、缺少宽度的格式说明符字符串。

返回值就是构造异常时传入的那个格式说明符（如 `%-d`、`%0d`、`%-s`），包含 `%` 和标志在内，不包含宽度。

## 返回值

返回类型为 `String`，非 `null`。返回的是构造时传入的同一个字符串引用，不会被复制或改写；内容与 `getMessage()` 相同。

## 示例

<!-- doctest java/util/MissingFormatWidthException/MissingFormatWidthExceptionBasics.java#getFormatSpecifier -->
```java
System.out.println("new(\"%-d\").getFormatSpecifier(): " + new MissingFormatWidthException("%-d").getFormatSpecifier());
// => new("%-d").getFormatSpecifier(): %-d
System.out.println("new(\"%0d\").getFormatSpecifier(): " + new MissingFormatWidthException("%0d").getFormatSpecifier());
// => new("%0d").getFormatSpecifier(): %0d
try {
    String.format("%-s", "abc");
} catch (MissingFormatWidthException ex) {
    System.out.println("真实异常的 getFormatSpecifier(): [" + ex.getFormatSpecifier() + "]");
// => 真实异常的 getFormatSpecifier(): [%-s]
}
```
<!-- /doctest -->

直接构造时 `getFormatSpecifier()` 原样返回传入的说明符；由 `String.format("%-s", "abc")` 抛出时返回 `%-s`。

## 版本兼容性

{{Compat java.util.MissingFormatWidthException#getFormatSpecifier}}

## 参见

- {{Jref java.util.MissingFormatWidthException#getMessage}} —— 同样返回格式说明符作为消息
- {{Jref java.util.MissingFormatWidthException#MissingFormatWidthException}} —— 构造时传入格式说明符
- [`MissingFormatWidthException`](../index.md) —— 这个类型的全部成员

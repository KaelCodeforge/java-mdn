---
title: getMessage()
compat: java.util.MissingFormatArgumentException#getMessage
---

# getMessage()

```java
public String getMessage()
```

## 描述

按照 `Throwable.getMessage()` 的约定，返回此 throwable 的详细消息字符串。`MissingFormatArgumentException` 重写了 `getMessage()`：把缺失参数的格式说明符按 `Format specifier '<说明符>'` 的格式拼成一个字符串。

实现等价于 `"Format specifier '" + s + "'"`，其中 `s` 是构造时传入并由 `getFormatSpecifier()` 返回的说明符。

## 返回值

返回非 `null` 的 `String`，格式为 `Format specifier '<说明符>'`，说明符两侧各有一个单引号（`Throwable.getMessage()` 的一般契约允许详细消息为 `null`，但本类的实现总会生成非 `null` 的消息）。每次调用都会重新拼接消息；它只用于展示，不包含堆栈信息。

## 示例

<!-- doctest java/util/MissingFormatArgumentException/MissingFormatArgumentBasics.java#getMessage -->
```java
System.out.println(new MissingFormatArgumentException("%s").getMessage());
// => Format specifier '%s'
System.out.println(new MissingFormatArgumentException("%2$s").getMessage());
// => Format specifier '%2$s'
try {
    String.format("%s %s", "a");
} catch (MissingFormatArgumentException ex) {
    System.out.println("抛出时的 getMessage(): " + ex.getMessage());
// => 抛出时的 getMessage(): Format specifier '%s'
}
```
<!-- /doctest -->

无论直接构造还是由 `String.format` 抛出，消息都是 `Format specifier '<说明符>'`，例如 `Format specifier '%s'`、`Format specifier '%2$s'`。

## 版本兼容性

{{Compat java.util.MissingFormatArgumentException#getMessage}}

## 参见

- {{Jref java.util.MissingFormatArgumentException#getFormatSpecifier}} —— 消息里的说明符来源
- {{Jref java.util.MissingFormatArgumentException#MissingFormatArgumentException}} —— 构造异常并保存说明符
- [`MissingFormatArgumentException`](../index.md) —— 这个类型的全部成员

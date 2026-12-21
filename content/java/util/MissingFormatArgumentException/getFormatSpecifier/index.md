---
title: getFormatSpecifier()
compat: java.util.MissingFormatArgumentException#getFormatSpecifier
---

# getFormatSpecifier()

```java
public String getFormatSpecifier()
```

## 描述

返回没有对应参数的格式说明符。

返回值就是构造异常时传入的格式说明符字符串。由 `String.format` 抛出时，它包含完整的说明符（从 `%` 到转换字符），例如参数不足时的 `"%s"`，或参数索引越界时的 `"%2$s"`。

## 返回值

返回 `String`，内容为构造时传入的格式说明符，不会是 `null`（构造器拒绝 `null`）。返回的是构造器保存的同一个字符串引用，不是副本；如果直接构造时传入空串，则返回空串。

## 示例

<!-- doctest java/util/MissingFormatArgumentException/MissingFormatArgumentBasics.java#getFormatSpecifier -->
```java
String spec = "%2$s";
MissingFormatArgumentException specEx = new MissingFormatArgumentException(spec);
System.out.println("new(\"%2$s\").getFormatSpecifier(): " + specEx.getFormatSpecifier());
// => new("%2$s").getFormatSpecifier(): %2$s
System.out.println("返回构造时传入的同一个字符串引用: " + (specEx.getFormatSpecifier() == spec));
// => 返回构造时传入的同一个字符串引用: true
try {
    String.format("%d %s", 1);
} catch (MissingFormatArgumentException ex) {
    System.out.println("真实异常的 getFormatSpecifier(): " + ex.getFormatSpecifier());
// => 真实异常的 getFormatSpecifier(): %s
}
```
<!-- /doctest -->

直接构造时原样返回传入的字符串（同一引用）；真实异常中，`String.format("%d %s", 1)` 的 `getFormatSpecifier()` 返回 `%s`。

## 版本兼容性

{{Compat java.util.MissingFormatArgumentException#getFormatSpecifier}}

## 参见

- {{Jref java.util.MissingFormatArgumentException#MissingFormatArgumentException}} —— 格式说明符的来源
- {{Jref java.util.MissingFormatArgumentException#getMessage}} —— 格式说明符在诊断消息中的呈现
- [`MissingFormatArgumentException`](../index.md) —— 这个类型的全部成员

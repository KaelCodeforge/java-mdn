---
title: toString()
compat: java.util.Optional#toString
---

# toString()

```java
public String toString()
```

## 描述

`Optional` 的 **`toString`** 返回适合调试的非空字符串表示。

规范要求：如果有值，结果必须包含该值的字符串表示；空的与有值的 `Optional` 必须能明确区分。精确的呈现格式并未规定，可能随实现或版本变化；当前实现中，有值时形如 `Optional[值]`，没有值时是 `Optional.empty`。不要解析这个字符串来读取值，取值请用 {{Jref java.util.Optional#get}} 等方法。

## 返回值

返回表示该实例的字符串；有值时包含所存值的字符串表示，没有时是一个可与有值状态区分的固定表示。

## 示例

<!-- doctest java/util/Optional/OptionalBasics.java#toString-basic -->
```java
System.out.println("有值 = " + Optional.of("abc").toString());
// => 有值 = Optional[abc]
System.out.println("空 = " + Optional.<String>empty().toString());
// => 空 = Optional.empty
System.out.println("null 值不会出现: " + Optional.ofNullable((String) null).toString());
// => null 值不会出现: Optional.empty
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Optional#toString}}

## 参见

- {{Jref java.util.Optional#ofNullable}} —— 构造可能为空的实例
- {{Jref java.util.Optional#get}} —— 正式地取出值
- [`Optional`](../index.md) —— 这个类型的全部成员

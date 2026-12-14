---
title: Builder()
compat: java.util.Locale#Builder
generated: true
---

# Builder()

`Locale` 的 `Builder` 是静态方法，不接收参数，返回 `class`。

```java
public static class Builder()
```

> 规范原文：Builder is used to build instances of Locale from values configured by the setters. Unlike the Locale constructors, the Builder checks if a value configured by a setter satisfies the syntax requirements defined by the Locale class. A Locale object created by a Builder is well-formed and can be transformed to a well-formed IETF BCP 47 language tag without losing information. Note: The Locale class…

## 返回值

返回 `class`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Locale#Builder}}

## 参见

- {{Jref java.util.Locale#Category}} —— 同类的成员，放在一起看更清楚
- {{Jref java.util.Locale#FilteringMode}} —— 同类的成员，放在一起看更清楚
- [`Locale`](../index.md) —— 这个类型的全部成员
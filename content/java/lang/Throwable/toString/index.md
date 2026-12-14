---
title: toString()
compat: java.lang.Throwable#toString
generated: true
---

# toString()

`Throwable` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Returns a short description of this throwable. The result is the concatenation of: &lt;ul&gt; &lt;li&gt; the name of the class of this object &lt;li&gt; ": " (a colon and a space) &lt;li&gt; the result of invoking this object's #getLocalizedMessage method &lt;/ul&gt; If getLocalizedMessage returns null, then just the class name is returned

## 返回值

a string representation of this throwable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#toString}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员
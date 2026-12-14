---
title: toString()
compat: java.lang.StackTraceElement#toString
generated: true
---

# toString()

`StackTraceElement` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Returns a string representation of this stack trace element. The format of this string depends on the implementation, but the following examples may be regarded as typical: &lt;ul&gt; &lt;li&gt; "MyClass.mash(MyClass.java:9)" - Here, "MyClass" is the fully-qualified name of the class containing the execution point represented by this stack trace element, "mash" is the name of the method containing…

## 返回值

返回 `String`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackTraceElement#toString}}

## 参见

- {{Jref java.lang.StackTraceElement#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackTraceElement#getClassName}} —— 同类的方法，放在一起看更清楚
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
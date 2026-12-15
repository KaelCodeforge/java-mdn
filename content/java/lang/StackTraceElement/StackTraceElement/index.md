---
title: StackTraceElement(...)
compat: java.lang.StackTraceElement#StackTraceElement
generated: true
---

# StackTraceElement(...)

`StackTraceElement` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public StackTraceElement(String declaringClass, String methodName, String fileName, int lineNumber)
```

> 规范原文：Creates a stack trace element representing the specified execution point

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>declaringClass</code></dt>
<dd>the fully qualified name of the class containing the execution point represented by the st…</dd>
<dt><code>methodName</code></dt>
<dd>the name of the method containing the execution point represented by the stack trace eleme…</dd>
<dt><code>fileName</code></dt>
<dd>the name of the file containing the execution point represented by the stack trace element…</dd>
<dt><code>lineNumber</code></dt>
<dd>the line number of the source line containing the execution point represented by this stac…</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if declaringClass or methodName is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackTraceElement#StackTraceElement}}

## 参见

- {{Jref java.lang.StackTraceElement#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackTraceElement#getClassName}} —— 同类的方法，放在一起看更清楚
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
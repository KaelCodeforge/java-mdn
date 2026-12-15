---
title: equals()
compat: java.lang.StackTraceElement#equals
generated: true
---

# equals()

`StackTraceElement` 的 `equals` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean equals(Object object)
```

> 规范原文：Returns true if the specified object is another StackTraceElement instance representing the same execution point as this instance. Two stack trace elements a and b are equal if and only if: &lt;pre&gt;equals(a.getFileName(), b.getFileName()) && a.getLineNumber() == b.getLineNumber()) && equals(a.getClassName(), b.getClassName()) && equals(a.getMethodName(), b.getMethodName()) &lt;/pre&gt; where eq…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>object</code></dt>
<dd>the object to be compared with this stack trace element</dd>
</dl>

## 返回值

true if the specified object is another StackTraceElement instance representing the same execution point as this instance

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StackTraceElement#equals}}

## 参见

- {{Jref java.lang.StackTraceElement#getClassName}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StackTraceElement#getFileName}} —— 同类的方法，放在一起看更清楚
- [`StackTraceElement`](../index.md) —— 这个类型的全部成员
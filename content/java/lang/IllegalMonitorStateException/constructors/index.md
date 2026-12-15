---
title: IllegalMonitorStateException(...)
compat: java.lang.IllegalMonitorStateException#constructors
generated: true
---

# IllegalMonitorStateException(...)

`IllegalMonitorStateException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public IllegalMonitorStateException()
public IllegalMonitorStateException(String str)
```

> 规范原文：Thrown to indicate that a thread has attempted to wait on an object's monitor or to notify other threads waiting on an object's monitor without owning the specified monitor

> 其余重载：Constructs an IllegalMonitorStateException with the specified detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.IllegalMonitorStateException#IllegalMonitorStateException, java.lang.IllegalMonitorStateException#IllegalMonitorStateException-String}}

## 参见

- [`IllegalMonitorStateException`](../index.md) —— 这个类型的全部成员
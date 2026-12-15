---
title: TooManyListenersException(...)
compat: java.util.TooManyListenersException#constructors
generated: true
---

# TooManyListenersException(...)

`TooManyListenersException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public TooManyListenersException()
public TooManyListenersException(String str)
```

> 规范原文：The TooManyListenersException Exception is used as part of the Java Event model to annotate and implement a unicast special case of a multicast Event Source. The presence of a "throws TooManyListenersException" clause on any given concrete implementation of the normally multicast "void addXyzEventListener" event listener registration pattern is used to annotate that interface as implementing a uni…

> 其余重载：Constructs a TooManyListenersException with the specified detail message. A detail message is a String that describes this particular exception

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

{{Compat java.util.TooManyListenersException#TooManyListenersException, java.util.TooManyListenersException#TooManyListenersException-String}}

## 参见

- [`TooManyListenersException`](../index.md) —— 这个类型的全部成员
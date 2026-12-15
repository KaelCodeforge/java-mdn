---
title: NullPointerException(...)
compat: java.lang.NullPointerException#constructors
generated: true
---

# NullPointerException(...)

`NullPointerException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public NullPointerException()
public NullPointerException(String str)
```

> 规范原文：Thrown when an application attempts to use null in a case where an object is required. These include: &lt;ul&gt; &lt;li&gt;Calling the instance method of a null object. &lt;li&gt;Accessing or modifying the field of a null object. &lt;li&gt;Taking the length of null as if it were an array. &lt;li&gt;Accessing or modifying the slots of null as if it were an array. &lt;li&gt;Throwing null as if it we…

> 其余重载：Constructs a NullPointerException with the specified detail message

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

{{Compat java.lang.NullPointerException#NullPointerException, java.lang.NullPointerException#NullPointerException-String}}

## 参见

- [`NullPointerException`](../index.md) —— 这个类型的全部成员
---
title: InstantiationException(...)
compat: java.lang.InstantiationException#constructors
generated: true
---

# InstantiationException(...)

`InstantiationException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public InstantiationException()
public InstantiationException(String str)
```

> 规范原文：Thrown when an application tries to create an instance of a class using the newInstance method in class Class, but the specified class object cannot be instantiated. The instantiation can fail for a variety of reasons including but not limited to: &lt;ul&gt; &lt;li&gt; the class object represents an abstract class, an interface, an array class, a primitive type, or void &lt;li&gt; the class has no…

> 其余重载：Constructs an InstantiationException with the specified detail message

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

{{Compat java.lang.InstantiationException#InstantiationException, java.lang.InstantiationException#InstantiationException-String}}

## 参见

- [`InstantiationException`](../index.md) —— 这个类型的全部成员
---
title: InstantiationError(...)
compat: java.lang.InstantiationError#constructors
generated: true
---

# InstantiationError(...)

`InstantiationError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public InstantiationError()
public InstantiationError(String str)
```

> 规范原文：Thrown when an application tries to use the Java new construct to instantiate an abstract class or an interface. Normally, this error is caught by the compiler; this error can only occur at run time if the definition of a class has incompatibly changed

> 其余重载：Constructs an InstantiationError with the specified detail message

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

{{Compat java.lang.InstantiationError#InstantiationError, java.lang.InstantiationError#InstantiationError-String}}

## 参见

- [`InstantiationError`](../index.md) —— 这个类型的全部成员
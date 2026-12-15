---
title: TypeNotPresentException(...)
compat: java.lang.TypeNotPresentException#TypeNotPresentException
generated: true
---

# TypeNotPresentException(...)

`TypeNotPresentException` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public TypeNotPresentException(String typeName, Throwable cause)
```

> 规范原文：Thrown when an application tries to access a type using a string representing the type's name, but no definition for the type with the specified name can be found. This exception differs from ClassNotFoundException in that ClassNotFoundException is a checked exception, whereas this exception is unchecked. Note that this exception may be used when undefined type variables are accessed as well as wh…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>typeName</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>cause</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.TypeNotPresentException#TypeNotPresentException}}

## 参见

- {{Jref java.lang.TypeNotPresentException#typeName}} —— 同类的方法，放在一起看更清楚
- [`TypeNotPresentException`](../index.md) —— 这个类型的全部成员
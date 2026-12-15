---
title: NoClassDefFoundError(...)
compat: java.lang.NoClassDefFoundError#constructors
generated: true
---

# NoClassDefFoundError(...)

`NoClassDefFoundError` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public NoClassDefFoundError()
public NoClassDefFoundError(String str)
```

> 规范原文：Thrown if the Java Virtual Machine or a ClassLoader instance tries to load in the definition of a class (as part of a normal method call or as part of creating a new instance using the new expression) and no definition of the class could be found. The searched-for class definition existed when the currently executing class was compiled, but the definition can no longer be found

> 其余重载：Constructs a NoClassDefFoundError with the specified detail message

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

{{Compat java.lang.NoClassDefFoundError#NoClassDefFoundError, java.lang.NoClassDefFoundError#NoClassDefFoundError-String}}

## 参见

- [`NoClassDefFoundError`](../index.md) —— 这个类型的全部成员
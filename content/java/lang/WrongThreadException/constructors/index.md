---
title: WrongThreadException(...)
compat: java.lang.WrongThreadException#constructors
generated: true
---

# WrongThreadException(...)

`WrongThreadException` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public WrongThreadException()
public WrongThreadException(String string)
public WrongThreadException(String message, Throwable cause)
public WrongThreadException(Throwable cause)
```

> 规范原文：Thrown to indicate that a method has been called on the wrong thread

> 其余重载：Constructs a WrongThreadException with the given detail message

> 其余重载：Constructs a WrongThreadException with the given detail message and cause

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>the String that contains a detailed message, can be null</dd>
<dt><code>message</code></dt>
<dd>the detail message, can be null</dd>
<dt><code>cause</code></dt>
<dd>the cause, can be null</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.WrongThreadException#WrongThreadException, java.lang.WrongThreadException#WrongThreadException-String, java.lang.WrongThreadException#WrongThreadException-String-Throwable, java.lang.WrongThreadException#WrongThreadException-Throwable}}

## 参见

- [`WrongThreadException`](../index.md) —— 这个类型的全部成员
---
title: Enum(...)
compat: java.lang.Enum#Enum
generated: true
---

# Enum(...)

`Enum` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
protected Enum(String name, int ordinal)
```

> 规范原文：Sole constructor. Programmers cannot invoke this constructor. It is for use by code emitted by the compiler in response to enum type declarations

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>- The name of this enum constant, which is the identifier used to declare it</dd>
<dt><code>ordinal</code></dt>
<dd>- The ordinal of this enumeration constant (its position in the enum declaration, where th…</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#Enum}}

## 参见

- {{Jref java.lang.Enum#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#compareTo}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员
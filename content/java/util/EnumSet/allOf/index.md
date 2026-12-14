---
title: allOf()
compat: java.util.EnumSet#allOf
generated: true
---

# allOf()

`EnumSet` 的 `allOf` 是静态方法，接收 1 个参数，返回 `EnumSet<E>`。

```java
public static EnumSet<E> allOf(Class<E>)
```

> 规范原文：Creates an enum set containing all of the elements in the specified element type

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>The class of the elements in the set</dd>
<dt><code>elementType</code></dt>
<dd>the class object of the element type for this enum set</dd>
</dl>

## 返回值

An enum set containing all the elements in the specified type

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if elementType is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumSet#allOf}}

## 参见

- {{Jref java.util.EnumSet#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumSet#complementOf}} —— 同类的方法，放在一起看更清楚
- [`EnumSet`](../index.md) —— 这个类型的全部成员
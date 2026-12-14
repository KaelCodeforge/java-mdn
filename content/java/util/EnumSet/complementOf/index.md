---
title: complementOf()
compat: java.util.EnumSet#complementOf
generated: true
---

# complementOf()

`EnumSet` 的 `complementOf` 是静态方法，接收 1 个参数，返回 `EnumSet<E>`。

```java
public static EnumSet<E> complementOf(java.util.EnumSet<E>)
```

> 规范原文：Creates an enum set with the same element type as the specified enum set, initially containing all the elements of this type that are not contained in the specified set

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;E&gt;</code></dt>
<dd>The class of the elements in the enum set</dd>
<dt><code>s</code></dt>
<dd>the enum set from whose complement to initialize this enum set</dd>
</dl>

## 返回值

The complement of the specified set in this set

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if s is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumSet#complementOf}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumSet#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumSet`](../index.md) —— 这个类型的全部成员
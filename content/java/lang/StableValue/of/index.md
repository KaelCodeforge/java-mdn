---
title: of()
compat: java.lang.StableValue#of
generated: true
---

# of()

```java
public static StableValue<T> of()
public static StableValue<T> of(T contents)
```

## 描述

创建未设置内容的稳定值，或创建时直接给出内容

`StableValue` 的 `of` 是静态方法，返回 `StableValue<T>`，共 2 个重载。

> 规范原文：a new unset stable value An unset stable value has no contents

> 其余重载：a new pre-set stable value with the provided contents

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>contents</code></dt>
<dd>to set</dd>
</dl>

## 返回值

返回 `StableValue<T>`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StableValue#of, java.lang.StableValue#of-T}}

## 参见

- {{Jref java.lang.StableValue#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StableValue#function}} —— 同类的方法，放在一起看更清楚
- [`StableValue`](../index.md) —— 这个类型的全部成员
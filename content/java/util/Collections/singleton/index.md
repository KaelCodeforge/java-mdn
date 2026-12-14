---
title: singleton()
compat: java.util.Collections#singleton
generated: true
---

# singleton()

`Collections` 的 `singleton` 是静态方法，接收 1 个参数，返回 `Set<T>`。

```java
public static Set<T> singleton(T)
```

> 规范原文：Returns an immutable set containing only the specified object. The returned set is serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the objects in the set</dd>
<dt><code>o</code></dt>
<dd>the sole object to be stored in the returned set</dd>
</dl>

## 返回值

an immutable set containing only the specified object

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#singleton}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员
---
title: nCopies()
compat: java.util.Collections#nCopies
generated: true
---

# nCopies()

`Collections` 的 `nCopies` 是静态方法，接收 2 个参数，返回 `List<T>`。

```java
public static List<T> nCopies(int, T)
```

> 规范原文：Returns an immutable list consisting of n copies of the specified object. The newly allocated data object is tiny (it contains a single reference to the data object). This method is useful in combination with the List.addAll method to grow lists. The returned list is serializable

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>&lt;T&gt;</code></dt>
<dd>the class of the object to copy and of the objects in the returned list</dd>
<dt><code>n</code></dt>
<dd>the number of elements in the returned list</dd>
<dt><code>o</code></dt>
<dd>the element to appear repeatedly in the returned list</dd>
</dl>

## 返回值

an immutable list consisting of n copies of the specified object

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if n &lt; 0 | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collections#nCopies}}

## 参见

- {{Jref java.util.Collections#addAll}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collections#asLifoQueue}} —— 同类的方法，放在一起看更清楚
- [`Collections`](../index.md) —— 这个类型的全部成员
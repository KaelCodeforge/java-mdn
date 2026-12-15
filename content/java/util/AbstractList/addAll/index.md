---
title: addAll()
compat: java.util.AbstractList#addAll
generated: true
---

# addAll()

`AbstractList` 的 `addAll` 是实例方法，接收 2 个参数，返回 `boolean`。

```java
public boolean addAll(int index, java.util.Collection<? extends E> collection)
```

> 规范原文：This implementation gets an iterator over the specified collection and iterates over it, inserting the elements obtained from the iterator into this list at the appropriate position, one at a time, using add(int, E). Many implementations will override this method for efficiency. Note that this implementation throws an UnsupportedOperationException unless E) is overridden

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>collection</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `boolean`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `UnsupportedOperationException` |
| javadoc 只列了类型，没写条件 | `ClassCastException` |
| javadoc 只列了类型，没写条件 | `NullPointerException` |
| javadoc 只列了类型，没写条件 | `IllegalArgumentException` |
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#addAll}}

## 参见

- {{Jref java.util.AbstractList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#clear}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员
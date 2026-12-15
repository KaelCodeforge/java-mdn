---
title: lastIndexOf()
compat: java.util.AbstractList#lastIndexOf
generated: true
---

# lastIndexOf()

`AbstractList` 的 `lastIndexOf` 是实例方法，接收 1 个参数，返回 `int`。

```java
public int lastIndexOf(Object obj)
```

> 规范原文：This implementation first gets a list iterator that points to the end of the list (with listIterator(size())). Then, it iterates backwards over the list until the specified element is found, or the beginning of the list is reached

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `int`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `ClassCastException` |
| javadoc 只列了类型，没写条件 | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractList#lastIndexOf}}

## 参见

- {{Jref java.util.AbstractList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractList#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractList`](../index.md) —— 这个类型的全部成员
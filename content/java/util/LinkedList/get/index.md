---
title: get()
compat: java.util.LinkedList#get
generated: true
---

# get()

`LinkedList` 的 `get` 是实例方法，接收 1 个参数，返回 `E`。

```java
public E get(int index)
```

> 规范原文：Returns the element at the specified position in this list

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>index of the element to return</dd>
</dl>

## 返回值

the element at the specified position in this list

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#get}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员
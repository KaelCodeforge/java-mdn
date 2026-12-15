---
title: listIterator()
compat: java.util.LinkedList#listIterator
generated: true
---

# listIterator()

`LinkedList` 的 `listIterator` 是实例方法，接收 1 个参数，返回 `ListIterator<E>`。

```java
public ListIterator<E> listIterator(int index)
```

> 规范原文：Returns a list-iterator of the elements in this list (in proper sequence), starting at the specified position in the list. Obeys the general contract of List.listIterator(int). The list-iterator is fail-fast: if the list is structurally modified at any time after the Iterator is created, in any way except through the list-iterator's own remove or add methods, the list-iterator will throw a Concurr…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>index</code></dt>
<dd>index of the first element to be returned from the list-iterator (by a call to next)</dd>
</dl>

## 返回值

a ListIterator of the elements in this list (in proper sequence), starting at the specified position in the list

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#listIterator}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员
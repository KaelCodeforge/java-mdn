---
title: pop()
compat: java.util.LinkedList#pop
generated: true
---

# pop()

`LinkedList` 的 `pop` 是实例方法，不接收参数，返回 `E`。

```java
public E pop()
```

> 规范原文：Pops an element from the stack represented by this list. In other words, removes and returns the first element of this list. This method is equivalent to #removeFirst()

## 返回值

the element at the front of this list (which is the top of the stack represented by this list)

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this list is empty | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.LinkedList#pop}}

## 参见

- {{Jref java.util.LinkedList#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.LinkedList#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`LinkedList`](../index.md) —— 这个类型的全部成员
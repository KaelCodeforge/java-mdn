---
title: remove()
compat: java.util.Iterator#remove
generated: true
---

# remove()

删掉刚才 next 返回的元素，边遍历边删就靠它

`Iterator` 的 `remove` 是实例方法，不接收参数。

```java
public void remove()
```

> 规范原文：Removes from the underlying collection the last element returned by this iterator (optional operation). This method can be called only once per call to #next. The behavior of an iterator is unspecified if the underlying collection is modified while the iteration is in progress in any way other than by calling this method

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the remove operation is not supported by this iterator | `UnsupportedOperationException` |
| if the next method has not yet been called, or the remove method has a… | `IllegalStateException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Iterator#remove}}

## 参见

- {{Jref java.util.Iterator#forEachRemaining}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Iterator#hasNext}} —— 同类的方法，放在一起看更清楚
- [`Iterator`](../index.md) —— 这个类型的全部成员
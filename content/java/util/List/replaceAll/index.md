---
title: replaceAll()
compat: java.util.List#replaceAll
generated: true
---

# replaceAll()

对每个元素就地套一个函数换掉

`List` 的 `replaceAll` 是实例方法，接收 1 个参数。

```java
public void replaceAll(java.util.function.UnaryOperator<E> operator)
```

> 规范原文：Replaces each element of this list with the result of applying the operator to that element. Errors or runtime exceptions thrown by the operator are relayed to the caller

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>operator</code></dt>
<dd>the operator to apply to each element</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if this list is unmodifiable. Implementations may throw this exception… | `UnsupportedOperationException` |
| if the specified operator is null or if the operator result is a null… | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.List#replaceAll}}

## 参见

- {{Jref java.util.List#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.List#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`List`](../index.md) —— 这个类型的全部成员
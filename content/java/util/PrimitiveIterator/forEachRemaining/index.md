---
title: forEachRemaining()
compat: java.util.PrimitiveIterator#forEachRemaining
generated: true
---

# forEachRemaining()

`PrimitiveIterator` 的 `forEachRemaining` 是实例方法，接收 1 个参数。

```java
public abstract void forEachRemaining(T_CONS action)
```

> 规范原文：Returns the next int element in the iteration

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>action</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

the next int element in the iteration

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the iteration has no more elements | `NoSuchElementException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PrimitiveIterator#forEachRemaining}}

## 参见

- {{Jref java.util.PrimitiveIterator#OfDouble}} —— 同类的成员，放在一起看更清楚
- {{Jref java.util.PrimitiveIterator#OfInt}} —— 同类的成员，放在一起看更清楚
- [`PrimitiveIterator`](../index.md) —— 这个类型的全部成员
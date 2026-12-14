---
title: reversed()
compat: java.util.Comparator#reversed
generated: true
---

# reversed()

当前比较器的结果取反

`Comparator` 的 `reversed` 是实例方法，不接收参数，返回 `Comparator<T>`。

```java
public Comparator<T> reversed()
```

> 规范原文：Indicates whether some other object is equal to this comparator. This method must obey the general contract of Object#equals(Object). Additionally, this method can return true only if the specified object is also a comparator and it imposes the same ordering as this comparator. Thus, comp1.equals(comp2) implies that sgn(comp1.compare(o1, o2))==sgn(comp2.compare(o1, o2)) for every object reference…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>the reference object with which to compare</dd>
</dl>

## 返回值

true only if the specified object is also a comparator and it imposes the same ordering as this comparator

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Comparator#reversed}}

## 参见

- {{Jref java.util.Comparator#compare}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}} —— 同类的方法，放在一起看更清楚
- [`Comparator`](../index.md) —— 这个类型的全部成员
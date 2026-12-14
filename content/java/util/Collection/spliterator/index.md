---
title: spliterator()
compat: java.util.Collection#spliterator
generated: true
---

# spliterator()

拿到可切分遍历的 Spliterator，流和并行都靠它

`Collection` 的 `spliterator` 是实例方法，不接收参数，返回 `Spliterator<E>`。

```java
public Spliterator<E> spliterator()
```

> 规范原文：Creates a Spliterator over the elements in this collection. Implementations should document characteristic values reported by the spliterator. Such characteristic values are not required to be reported if the spliterator reports Spliterator#SIZED and this collection contains no elements. The default implementation should be overridden by subclasses that can return a more efficient spliterator. In…

## 返回值

a Spliterator over the elements in this collection

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Collection#spliterator}}

## 参见

- {{Jref java.util.Collection#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Collection#addAll}} —— 同类的方法，放在一起看更清楚
- [`Collection`](../index.md) —— 这个类型的全部成员
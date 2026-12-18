---
title: AbstractQueue(...)
compat: java.util.AbstractQueue#AbstractQueue
generated: true
---

# AbstractQueue(...)

`AbstractQueue` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
protected AbstractQueue()
```

> 规范原文：This class provides skeletal implementations of some Queue operations. The implementations in this class are appropriate when the base implementation does not allow null elements. Methods add, remove, and element are based on offer, poll, and peek, respectively, but throw exceptions instead of indicating failure via false or null returns. A Queue implementation that extends this class must minimal…

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractQueue#AbstractQueue}}

## 参见

- {{Jref java.util.AbstractQueue#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractQueue#addAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractQueue`](../index.md) —— 这个类型的全部成员
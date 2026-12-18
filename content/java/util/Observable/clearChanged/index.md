---
title: clearChanged()
compat: java.util.Observable#clearChanged
generated: true
---

# clearChanged()

`Observable` 的 `clearChanged` 是实例方法，不接收参数。

```java
protected void clearChanged()
```

> 规范原文：Indicates that this object has no longer changed, or that it has already notified all of its observers of its most recent change, so that the hasChanged method will now return false. This method is called automatically by the notifyObservers methods

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Observable#clearChanged}}

## 参见

- {{Jref java.util.Observable#addObserver}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Observable#countObservers}} —— 同类的方法，放在一起看更清楚
- [`Observable`](../index.md) —— 这个类型的全部成员
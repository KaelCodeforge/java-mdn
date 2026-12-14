---
title: hasChanged()
compat: java.util.Observable#hasChanged
generated: true
---

# hasChanged()

`Observable` 的 `hasChanged` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean hasChanged()
```

> 规范原文：Tests if this object has changed

## 返回值

true if and only if the setChanged method has been called more recently than the clearChanged method on this object; false otherwise

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Observable#hasChanged}}

## 参见

- {{Jref java.util.Observable#addObserver}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Observable#countObservers}} —— 同类的方法，放在一起看更清楚
- [`Observable`](../index.md) —— 这个类型的全部成员
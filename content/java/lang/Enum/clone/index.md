---
title: clone()
compat: java.lang.Enum#clone
generated: true
---

# clone()

`Enum` 的 `clone` 是实例方法，不接收参数，返回 `Object`。

```java
protected final Object clone()
```

> 规范原文：Throws CloneNotSupportedException. This guarantees that enums are never cloned, which is necessary to preserve their "singleton" status

## 返回值

(never returns)

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#clone}}

## 参见

- {{Jref java.lang.Enum#compareTo}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#equals}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员
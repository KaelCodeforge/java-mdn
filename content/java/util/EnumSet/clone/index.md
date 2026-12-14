---
title: clone()
compat: java.util.EnumSet#clone
generated: true
---

# clone()

`EnumSet` 的 `clone` 是实例方法，不接收参数，返回 `EnumSet<E>`。

```java
public EnumSet<E> clone()
```

> 规范原文：Adds the specified range to this enum set, which is empty prior to the call

## 返回值

返回 `EnumSet<E>`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumSet#clone}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumSet#complementOf}} —— 同类的方法，放在一起看更清楚
- [`EnumSet`](../index.md) —— 这个类型的全部成员
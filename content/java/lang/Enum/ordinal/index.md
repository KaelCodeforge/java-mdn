---
title: ordinal()
compat: java.lang.Enum#ordinal
generated: true
---

# ordinal()

`Enum` 的 `ordinal` 是实例方法，不接收参数，返回 `int`。

```java
public int ordinal()
```

> 规范原文：The ordinal of this enumeration constant (its position in the enum declaration, where the initial constant is assigned an ordinal of zero). Most programmers will have no use for this field. It is designed for use by sophisticated enum-based data structures, such as java.util.EnumSet and java.util.EnumMap

## 返回值

返回 `int`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#ordinal}}

## 参见

- {{Jref java.lang.Enum#compareTo}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#equals}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员
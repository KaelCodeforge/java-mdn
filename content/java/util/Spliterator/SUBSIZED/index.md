---
title: SUBSIZED
compat: java.util.Spliterator#SUBSIZED
generated: true
---

# SUBSIZED

`Spliterator` 的 `SUBSIZED` 字段，类型 `int`，不可变，属于类本身。

```java
public static final int SUBSIZED
```

> 规范原文：Characteristic value signifying that all Spliterators resulting from trySplit() will be both #SIZED and #SUBSIZED. (This means that all child Spliterators, whether direct or indirect, will be SIZED.) A Spliterator that does not report SIZED as required by SUBSIZED is inconsistent and no guarantees can be made about any computation using that Spliterator

## 字段值

类型 `int`。标记为 `final`，赋值后不再改变。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Spliterator#SUBSIZED}}

## 参见

- {{Jref java.util.Spliterator#CONCURRENT}} —— 同类的字段，放在一起看更清楚
- {{Jref java.util.Spliterator#DISTINCT}} —— 同类的字段，放在一起看更清楚
- [`Spliterator`](../index.md) —— 这个类型的全部成员
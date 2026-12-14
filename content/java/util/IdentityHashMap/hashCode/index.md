---
title: hashCode()
compat: java.util.IdentityHashMap#hashCode
generated: true
---

# hashCode()

`IdentityHashMap` 的 `hashCode` 是实例方法，不接收参数，返回 `int`。

```java
public int hashCode()
```

> 规范原文：Returns the hash code value for this map. The hash code of a map is defined to be the sum of the hash codes of each entry in the map's entrySet() view. This ensures that m1.equals(m2) implies that m1.hashCode()==m2.hashCode() for any two IdentityHashMap instances m1 and m2, as required by the general contract of Object#hashCode. Owing to the reference-equality-based semantics of the Map.Entry inst…

## 返回值

the hash code value for this map

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IdentityHashMap#hashCode}}

## 参见

- {{Jref java.util.IdentityHashMap#clear}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.IdentityHashMap#clone}} —— 同类的方法，放在一起看更清楚
- [`IdentityHashMap`](../index.md) —— 这个类型的全部成员
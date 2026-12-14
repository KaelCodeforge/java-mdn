---
title: hashCode()
compat: java.util.AbstractSet#hashCode
generated: true
---

# hashCode()

`AbstractSet` 的 `hashCode` 是实例方法，不接收参数，返回 `int`。

```java
public int hashCode()
```

> 规范原文：Returns the hash code value for this set. The hash code of a set is defined to be the sum of the hash codes of the elements in the set, where the hash code of a null element is defined to be zero. This ensures that s1.equals(s2) implies that s1.hashCode()==s2.hashCode() for any two sets s1 and s2, as required by the general contract of Object#hashCode. This implementation iterates over the set, ca…

## 返回值

the hash code value for this set

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.AbstractSet#hashCode}}

## 参见

- {{Jref java.util.AbstractSet#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.AbstractSet#removeAll}} —— 同类的方法，放在一起看更清楚
- [`AbstractSet`](../index.md) —— 这个类型的全部成员
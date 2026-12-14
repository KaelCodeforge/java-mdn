---
title: toString()
compat: java.util.StringJoiner#toString
generated: true
---

# toString()

`StringJoiner` 的 `toString` 是实例方法，不接收参数，返回 `String`。

```java
public String toString()
```

> 规范原文：Returns the current value, consisting of the prefix, the values added so far separated by the delimiter, and the suffix, unless no elements have been added in which case, the prefix + suffix or the emptyValue characters are returned

## 返回值

the string representation of this StringJoiner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringJoiner#toString}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringJoiner#length}} —— 同类的方法，放在一起看更清楚
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
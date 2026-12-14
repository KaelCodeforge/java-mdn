---
title: length()
compat: java.util.StringJoiner#length
generated: true
---

# length()

`StringJoiner` 的 `length` 是实例方法，不接收参数，返回 `int`。

```java
public int length()
```

> 规范原文：Returns the length of the String representation of this StringJoiner. Note that if no add methods have been called, then the length of the String representation (either prefix + suffix or emptyValue) will be returned. The value should be equivalent to toString().length()

## 返回值

the length of the current value of StringJoiner

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.StringJoiner#length}}

## 参见

- {{Jref java.util.StringJoiner#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.StringJoiner#merge}} —— 同类的方法，放在一起看更清楚
- [`StringJoiner`](../index.md) —— 这个类型的全部成员
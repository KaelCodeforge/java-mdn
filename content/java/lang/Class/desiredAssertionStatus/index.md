---
title: desiredAssertionStatus()
compat: java.lang.Class#desiredAssertionStatus
generated: true
---

# desiredAssertionStatus()

`Class` 的 `desiredAssertionStatus` 是实例方法，不接收参数，返回 `boolean`。

```java
public boolean desiredAssertionStatus()
```

> 规范原文：Returns the assertion status that would be assigned to this class if it were to be initialized at the time this method is invoked. If this class has had its assertion status set, the most recent setting will be returned; otherwise, if any package default assertion status pertains to this class, the most recent setting for the most specific pertinent package default assertion status is returned; ot…

## 返回值

the desired assertion status of the specified class

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Class#desiredAssertionStatus}}

## 参见

- {{Jref java.lang.Class#asSubclass}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Class#cast}} —— 同类的方法，放在一起看更清楚
- [`Class`](../index.md) —— 这个类型的全部成员
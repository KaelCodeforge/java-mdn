---
title: clone()
compat: java.lang.Thread#clone
generated: true
---

# clone()

`Thread` 的 `clone` 是实例方法，不接收参数，返回 `Object`。

```java
protected Object clone()
```

> 规范原文：Throws CloneNotSupportedException as a Thread can not be meaningfully cloned. Construct a new Thread instead

## 返回值

返回 `Object`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| always | `CloneNotSupportedException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#clone}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员
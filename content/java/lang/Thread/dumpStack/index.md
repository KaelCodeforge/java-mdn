---
title: dumpStack()
compat: java.lang.Thread#dumpStack
generated: true
---

# dumpStack()

`Thread` 的 `dumpStack` 是静态方法，不接收参数。

```java
public static void dumpStack()
```

> 规范原文：Prints a stack trace of the current thread to the standard error stream. This method is used only for debugging

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Thread#dumpStack}}

## 参见

- {{Jref java.lang.Thread#activeCount}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Thread#checkAccess}} —— 同类的方法，放在一起看更清楚
- [`Thread`](../index.md) —— 这个类型的全部成员
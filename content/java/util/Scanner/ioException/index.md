---
title: ioException()
compat: java.util.Scanner#ioException
generated: true
---

# ioException()

`Scanner` 的 `ioException` 是实例方法，不接收参数，返回 `IOException`。

```java
public IOException ioException()
```

> 规范原文：Returns the IOException last thrown by this Scanner's underlying Readable. This method returns null if no such exception exists

## 返回值

the last exception thrown by this scanner's readable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#ioException}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员
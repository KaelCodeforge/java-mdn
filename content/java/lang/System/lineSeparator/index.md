---
title: lineSeparator()
compat: java.lang.System#lineSeparator
generated: true
---

# lineSeparator()

`System` 的 `lineSeparator` 是静态方法，不接收参数，返回 `String`。

```java
public static String lineSeparator()
```

> 规范原文：Returns the system-dependent line separator string. It always returns the same value - the initial value of the property line.separator. On UNIX systems, it returns "\n"; on Microsoft Windows systems it returns "\r\n"

## 返回值

the system-dependent line separator string

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.System#lineSeparator}}

## 参见

- {{Jref java.lang.System#arraycopy}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.System#clearProperty}} —— 同类的方法，放在一起看更清楚
- [`System`](../index.md) —— 这个类型的全部成员
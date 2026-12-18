---
title: current()
compat: java.lang.ProcessHandle#current
generated: true
---

# current()

`ProcessHandle` 的 `current` 是静态方法，不接收参数，返回 `ProcessHandle`。

```java
public static ProcessHandle current()
```

> 规范原文：Returns a ProcessHandle for the current process. The ProcessHandle cannot be used to destroy the current process, use System.exit instead

## 返回值

a ProcessHandle for the current process

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the implementation does not support this operation | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessHandle#current}}

## 参见

- {{Jref java.lang.ProcessHandle#allProcesses}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessHandle#children}} —— 同类的方法，放在一起看更清楚
- [`ProcessHandle`](../index.md) —— 这个类型的全部成员
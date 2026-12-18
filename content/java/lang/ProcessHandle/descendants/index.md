---
title: descendants()
compat: java.lang.ProcessHandle#descendants
generated: true
---

# descendants()

`ProcessHandle` 的 `descendants` 是实例方法，不接收参数，返回 `Stream<ProcessHandle>`。

```java
public abstract Stream<ProcessHandle> descendants()
```

## 返回值

返回 `Stream<ProcessHandle>`。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessHandle#descendants}}

## 参见

- {{Jref java.lang.ProcessHandle#allProcesses}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessHandle#children}} —— 同类的方法，放在一起看更清楚
- [`ProcessHandle`](../index.md) —— 这个类型的全部成员
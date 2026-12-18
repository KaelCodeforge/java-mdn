---
title: of()
compat: java.lang.ProcessHandle#of
generated: true
---

# of()

`ProcessHandle` 的 `of` 是静态方法，接收 1 个参数，返回 `Optional<ProcessHandle>`。

```java
public static Optional<ProcessHandle> of(long value)
```

> 规范原文：Returns the native process ID of the process. The native process ID is an identification number that the operating system assigns to the process. The operating system may reuse the process ID after a process terminates. Use equals or compareTo to compare ProcessHandles

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>value</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

the native process ID of the process

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the implementation does not support this operation | `UnsupportedOperationException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessHandle#of}}

## 参见

- {{Jref java.lang.ProcessHandle#allProcesses}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessHandle#children}} —— 同类的方法，放在一起看更清楚
- [`ProcessHandle`](../index.md) —— 这个类型的全部成员
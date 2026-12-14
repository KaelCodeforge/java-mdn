---
title: start()
compat: java.lang.ProcessBuilder#start
generated: true
---

# start()

`ProcessBuilder` 的 `start` 是实例方法，不接收参数，返回 `Process`。

```java
public Process start()
```

> 规范原文：Starts a new process using the attributes of this process builder. The new process will invoke the command and arguments given by #command(), in a working directory as given by #directory(), with a process environment as given by #environment(). This method checks that the command is a valid operating system command. Which commands are valid is system-dependent, but at the very least the command m…

## 返回值

a new Process object for managing the subprocess

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if an element of the command list is null | `NullPointerException` |
| if the command is an empty list (has size 0) | `IndexOutOfBoundsException` |
| if a security manager exists and &lt;ul&gt; &lt;li&gt;its checkExec me… | `SecurityException` |
| if an I/O error occurs | `IOException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#start}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
---
title: exec()
compat: java.lang.Runtime#exec
generated: true
---

# exec()

`Runtime` 的 `exec` 是实例方法，返回 `Process`，共 6 个重载。

```java
public Process exec(String command)
public Process exec(String[] commandArray)
public Process exec(String command, String[] environment)
public Process exec(String[] commandArray, String[] environment)
public Process exec(String command, String[] environment, java.io.File directory)
public Process exec(String[] commandArray, String[] environment, java.io.File directory)
```

> 规范原文：Executes the specified string command in a separate process. This is a convenience method. An invocation of the form exec(command) behaves in exactly the same way as the invocation exec(command, null, null)

> 其余重载：Executes the specified command and arguments in a separate process. This is a convenience method. An invocation of the form exec(cmdarray) behaves in exactly the same way as the invocation exec(cmdarray, null, null)

> 其余重载：Executes the specified string command in a separate process with the specified environment. This is a convenience method. An invocation of the form exec(command, envp) behaves in exactly the same way as the invocation exec(command, envp, null)

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>command</code></dt>
<dd>a specified system command</dd>
<dt><code>commandArray</code></dt>
<dd>array containing the command to call and its arguments</dd>
<dt><code>environment</code></dt>
<dd>array of strings, each element of which has environment variable settings in the format na…</dd>
<dt><code>directory</code></dt>
<dd>the working directory of the subprocess, or null if the subprocess should inherit the work…</dd>
</dl>

## 返回值

A new Process object for managing the subprocess

## 异常

| 情况 | 抛出的异常 |
|---|---|
| If a security manager exists and its checkExec method doesn't allow cr… | `SecurityException` |
| If an I/O error occurs | `IOException` |
| If command is null | `NullPointerException` |
| If command is empty | `IllegalArgumentException` |
| If cmdarray is an empty array (has length 0) | `IndexOutOfBoundsException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#exec-String, java.lang.Runtime#exec-String-2, java.lang.Runtime#exec-String-String, java.lang.Runtime#exec-String-String-2, java.lang.Runtime#exec-String-String-File, java.lang.Runtime#exec-String-String-File-2}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员
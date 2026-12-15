---
title: command()
compat: java.lang.ProcessBuilder#command
generated: true
---

# command()

`ProcessBuilder` 的 `command` 是实例方法，不接收参数，返回 `List<String>`，共 3 个重载。

```java
public List<String> command()
public ProcessBuilder command(java.util.List<java.lang.String> command)
public ProcessBuilder command(String[] command)
```

> 规范原文：Returns this process builder's operating system program and arguments. The returned list is not a copy. Subsequent updates to the list will be reflected in the state of this process builder

> 其余重载：Sets this process builder's operating system program and arguments. This method does not make a copy of the command list. Subsequent updates to the list will be reflected in the state of the process builder. It is not checked whether command corresponds to a valid operating system command

> 其余重载：Sets this process builder's operating system program and arguments. This is a convenience method that sets the command to a string list containing the same strings as the command array, in the same order. It is not checked whether command corresponds to a valid operating system command

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>command</code></dt>
<dd>the list containing the program and its arguments</dd>
</dl>

## 返回值

- this process builder's program and its arguments
- this process builder

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#command, java.lang.ProcessBuilder#command-List, java.lang.ProcessBuilder#command-String}}

## 参见

- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#environment}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
---
title: ProcessBuilder(...)
compat: java.lang.ProcessBuilder#constructors
generated: true
---

# ProcessBuilder(...)

`ProcessBuilder` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public ProcessBuilder(java.util.List<java.lang.String> command)
public ProcessBuilder(String[] command)
```

> 规范原文：Constructs a process builder with the specified operating system program and arguments. This constructor does not make a copy of the command list. Subsequent updates to the list will be reflected in the state of the process builder. It is not checked whether command corresponds to a valid operating system command

> 其余重载：Constructs a process builder with the specified operating system program and arguments. This is a convenience constructor that sets the process builder's command to a string list containing the same strings as the command array, in the same order. It is not checked whether command corresponds to a v…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>command</code></dt>
<dd>the list containing the program and its arguments</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the argument is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#ProcessBuilder-List, java.lang.ProcessBuilder#ProcessBuilder-String}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
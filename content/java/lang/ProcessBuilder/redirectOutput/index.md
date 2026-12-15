---
title: redirectOutput()
compat: java.lang.ProcessBuilder#redirectOutput
generated: true
---

# redirectOutput()

`ProcessBuilder` 的 `redirectOutput` 是实例方法，不接收参数，返回 `ProcessBuilder.Redirect`，共 3 个重载。

```java
public ProcessBuilder.Redirect redirectOutput()
public ProcessBuilder redirectOutput(java.io.File file)
public ProcessBuilder redirectOutput(ProcessBuilder.Redirect destination)
```

> 规范原文：Returns this process builder's standard output destination. Subprocesses subsequently started by this object's #start() method redirect their standard output to this destination. The initial value is Redirect.PIPE

> 其余重载：Sets this process builder's standard output destination to a file. This is a convenience method. An invocation of the form redirectOutput(file) behaves in exactly the same way as the invocation redirectOutput (Redirect.to(file))

> 其余重载：Sets this process builder's standard output destination. Subprocesses subsequently started by this object's #start() method send their standard output to this destination. If the destination is Redirect.PIPE (the initial value), then the standard output of a subprocess can be read using the input st…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>file</code></dt>
<dd>the new standard output destination</dd>
<dt><code>destination</code></dt>
<dd>the new standard output destination</dd>
</dl>

## 返回值

- this process builder's standard output destination
- this process builder

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the redirect does not correspond to a valid destination of data, th… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#redirectOutput, java.lang.ProcessBuilder#redirectOutput-File, java.lang.ProcessBuilder#redirectOutput-ProcessBuilderRedirect}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
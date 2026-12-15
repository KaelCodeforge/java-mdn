---
title: redirectInput()
compat: java.lang.ProcessBuilder#redirectInput
generated: true
---

# redirectInput()

`ProcessBuilder` 的 `redirectInput` 是实例方法，不接收参数，返回 `ProcessBuilder.Redirect`，共 3 个重载。

```java
public ProcessBuilder.Redirect redirectInput()
public ProcessBuilder redirectInput(java.io.File file)
public ProcessBuilder redirectInput(ProcessBuilder.Redirect source)
```

> 规范原文：Returns this process builder's standard input source. Subprocesses subsequently started by this object's #start() method obtain their standard input from this source. The initial value is Redirect.PIPE

> 其余重载：Sets this process builder's standard input source to a file. This is a convenience method. An invocation of the form redirectInput(file) behaves in exactly the same way as the invocation redirectInput (Redirect.from(file))

> 其余重载：Sets this process builder's standard input source. Subprocesses subsequently started by this object's #start() method obtain their standard input from this source. If the source is Redirect.PIPE (the initial value), then the standard input of a subprocess can be written to using the output stream re…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>file</code></dt>
<dd>the new standard input source</dd>
<dt><code>source</code></dt>
<dd>the new standard input source</dd>
</dl>

## 返回值

- this process builder's standard input source
- this process builder

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the redirect does not correspond to a valid source of data, that is… | `IllegalArgumentException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#redirectInput, java.lang.ProcessBuilder#redirectInput-File, java.lang.ProcessBuilder#redirectInput-ProcessBuilderRedirect}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#directory}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
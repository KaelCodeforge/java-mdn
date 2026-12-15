---
title: directory()
compat: java.lang.ProcessBuilder#directory
generated: true
---

# directory()

`ProcessBuilder` 的 `directory` 是实例方法，不接收参数，返回 `File`，共 2 个重载。

```java
public File directory()
public ProcessBuilder directory(java.io.File directory)
```

> 规范原文：Returns this process builder's working directory. Subprocesses subsequently started by this object's #start() method will use this as their working directory. The returned value may be null -- this means to use the working directory of the current Java process, usually the directory named by the system property user.dir, as the working directory of the child process

> 其余重载：Sets this process builder's working directory. Subprocesses subsequently started by this object's #start() method will use this as their working directory. The argument may be null -- this means to use the working directory of the current Java process, usually the directory named by the system prope…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>directory</code></dt>
<dd>the new working directory</dd>
</dl>

## 返回值

- this process builder's working directory
- this process builder

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.ProcessBuilder#directory, java.lang.ProcessBuilder#directory-File}}

## 参见

- {{Jref java.lang.ProcessBuilder#command}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.ProcessBuilder#environment}} —— 同类的方法，放在一起看更清楚
- [`ProcessBuilder`](../index.md) —— 这个类型的全部成员
---
title: Timer(...)
compat: java.util.Timer#constructors
generated: true
---

# Timer(...)

`Timer` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public Timer()
public Timer(String name)
public Timer(String name, boolean isDaemon)
public Timer(boolean isDaemon)
```

> 规范原文：Creates a new timer. The associated thread does not daemon

> 其余重载：Creates a new timer whose associated thread has the specified name. The associated thread does not daemon

> 其余重载：Creates a new timer whose associated thread has the specified name, and may be specified to daemon

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>name</code></dt>
<dd>the name of the associated thread</dd>
<dt><code>isDaemon</code></dt>
<dd>true if the associated thread should run as a daemon</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if name is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Timer#Timer, java.util.Timer#Timer-String, java.util.Timer#Timer-String-boolean, java.util.Timer#Timer-boolean}}

## 参见

- {{Jref java.util.Timer#cancel}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Timer#purge}} —— 同类的方法，放在一起看更清楚
- [`Timer`](../index.md) —— 这个类型的全部成员
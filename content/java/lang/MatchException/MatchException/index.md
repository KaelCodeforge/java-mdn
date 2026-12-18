---
title: MatchException(...)
compat: java.lang.MatchException#MatchException
generated: true
---

# MatchException(...)

`MatchException` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public MatchException(String string, Throwable cause)
```

> 规范原文：Thrown to indicate an unexpected failure in pattern matching. MatchException may be thrown when an exhaustive pattern matching language construct (such as a switch expression) encounters a value that does not match any of the specified patterns at run time, even though the construct has been deemed exhaustive. This is intentional and can arise from a number of cases: &lt;ul&gt; &lt;li&gt;Separate…

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>string</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
<dt><code>cause</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.MatchException#MatchException}}

## 参见

- [`MatchException`](../index.md) —— 这个类型的全部成员
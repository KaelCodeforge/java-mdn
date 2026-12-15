---
title: InterruptedException(...)
compat: java.lang.InterruptedException#constructors
generated: true
---

# InterruptedException(...)

`InterruptedException` 的构造器重载组，共 2 个重载，参数形状见下面的签名块。

```java
public InterruptedException()
public InterruptedException(String str)
```

> 规范原文：Thrown when a thread is waiting, sleeping, or otherwise occupied, and the thread is interrupted, either before or during the activity. Occasionally a method may wish to test whether the current thread has been interrupted, and if so, to immediately throw this exception. The following code can be used to achieve this effect: &lt;pre&gt; if (Thread.interrupted()) // Clears interrupted status! throw…

> 其余重载：Constructs an InterruptedException with the specified detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>str</code></dt>
<dd>the detail message</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.InterruptedException#InterruptedException, java.lang.InterruptedException#InterruptedException-String}}

## 参见

- [`InterruptedException`](../index.md) —— 这个类型的全部成员
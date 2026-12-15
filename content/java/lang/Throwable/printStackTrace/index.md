---
title: printStackTrace()
compat: java.lang.Throwable#printStackTrace
generated: true
---

# printStackTrace()

`Throwable` 的 `printStackTrace` 是实例方法，不接收参数，共 3 个重载。

```java
public void printStackTrace()
public void printStackTrace(java.io.PrintStream out)
public void printStackTrace(java.io.PrintWriter value)
```

> 规范原文：Prints this throwable and its backtrace to the standard error stream. This method prints a stack trace for this Throwable object on the error output stream that is the value of the field System.err. The first line of output contains the result of the #toString() method for this object. Remaining lines represent data previously recorded by the method #fillInStackTrace(). The format of this informat…

> 其余重载：Prints this throwable and its backtrace to the specified print stream

> 其余重载：Prints this throwable and its backtrace to the specified print writer

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>out</code></dt>
<dd>PrintStream to use for output</dd>
<dt><code>value</code></dt>
<dd>PrintWriter to use for output</dd>
</dl>

## 返回值

没有返回值（`void`），调用它只为产生副作用。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#printStackTrace, java.lang.Throwable#printStackTrace-PrintStream, java.lang.Throwable#printStackTrace-PrintWriter}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员
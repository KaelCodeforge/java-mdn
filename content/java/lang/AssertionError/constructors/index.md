---
title: AssertionError(...)
compat: java.lang.AssertionError#constructors
generated: true
---

# AssertionError(...)

`AssertionError` 的构造器重载组，共 9 个重载，参数形状见下面的签名块。

```java
public AssertionError()
public AssertionError(Object detailMessage)
public AssertionError(String message, Throwable cause)
public AssertionError(boolean detailMessage)
public AssertionError(char detailMessage)
public AssertionError(double detailMessage)
public AssertionError(float detailMessage)
public AssertionError(int detailMessage)
```

共 9 个重载，上面列的是前 8 个，其余形状同类。

> 规范原文：Thrown to indicate that an assertion has failed. The seven one-argument public constructors provided by this class ensure that the assertion error returned by the invocation: &lt;pre&gt; new AssertionError(expression) &lt;/pre&gt; has as its detail message the string conversion of expression (as defined in section 15.18.1.1 of &lt;cite&gt;The Java Language Specification&lt;/cite&gt;), regardless o…

> 其余重载：Constructs an AssertionError with its detail message derived from the specified object, which is converted to a string as defined in section 15.18.1.1 of &lt;cite&gt;The Java Language Specification&lt;/cite&gt;. If the specified object is an instance of Throwable, it becomes the cause of the newly c…

> 其余重载：Constructs a new AssertionError with the specified detail message and cause. Note that the detail message associated with cause is not automatically incorporated in this error's detail message

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>detailMessage</code></dt>
<dd>value to be used in constructing detail message</dd>
<dt><code>message</code></dt>
<dd>the detail message, may be null</dd>
<dt><code>cause</code></dt>
<dd>the cause, may be null</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.AssertionError#AssertionError, java.lang.AssertionError#AssertionError-Object, java.lang.AssertionError#AssertionError-String-Throwable, java.lang.AssertionError#AssertionError-boolean, java.lang.AssertionError#AssertionError-char, java.lang.AssertionError#AssertionError-double, java.lang.AssertionError#AssertionError-float, java.lang.AssertionError#AssertionError-int, java.lang.AssertionError#AssertionError-long}}

## 参见

- [`AssertionError`](../index.md) —— 这个类型的全部成员
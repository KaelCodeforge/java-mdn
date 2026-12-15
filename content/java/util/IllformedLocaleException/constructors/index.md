---
title: IllformedLocaleException(...)
compat: java.util.IllformedLocaleException#constructors
generated: true
---

# IllformedLocaleException(...)

`IllformedLocaleException` 的构造器重载组，共 3 个重载，参数形状见下面的签名块。

```java
public IllformedLocaleException()
public IllformedLocaleException(String message)
public IllformedLocaleException(String message, int errorIndex)
```

> 规范原文：Thrown by methods in Locale and Locale.Builder to indicate that an argument is not a well-formed BCP 47 tag

> 其余重载：Constructs a new IllformedLocaleException with the given message and -1 as the error index

> 其余重载：Constructs a new IllformedLocaleException with the given message and the error index. The error index is the approximate offset from the start of the ill-formed value to the point where the parse first detected an error. A negative error index value indicates either the error index is not applicable…

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>message</code></dt>
<dd>the message</dd>
<dt><code>errorIndex</code></dt>
<dd>the index</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.IllformedLocaleException#IllformedLocaleException, java.util.IllformedLocaleException#IllformedLocaleException-String, java.util.IllformedLocaleException#IllformedLocaleException-String-int}}

## 参见

- {{Jref java.util.IllformedLocaleException#getErrorIndex}} —— 同类的方法，放在一起看更清楚
- [`IllformedLocaleException`](../index.md) —— 这个类型的全部成员
---
title: StringBuilder(...)
compat: java.lang.StringBuilder#constructors
generated: true
---

# StringBuilder(...)

`StringBuilder` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public StringBuilder()
public StringBuilder(CharSequence seq)
public StringBuilder(String str)
public StringBuilder(int capacity)
```

> 规范原文：A mutable sequence of characters. This class provides an API compatible with StringBuffer, but with no guarantee of synchronization. This class is designed for use as a drop-in replacement for StringBuffer in places where the string buffer was being used by a single thread (as is generally the case). Where possible, it is recommended that this class be used in preference to StringBuffer as it will…

> 其余重载：Constructs a string builder that contains the same characters as the specified CharSequence. The initial capacity of the string builder is 16 plus the length of the CharSequence argument

> 其余重载：Constructs a string builder initialized to the contents of the specified string. The initial capacity of the string builder is 16 plus the length of the string argument

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>seq</code></dt>
<dd>the sequence to copy</dd>
<dt><code>str</code></dt>
<dd>the initial contents of the buffer</dd>
<dt><code>capacity</code></dt>
<dd>the initial capacity</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the capacity argument is less than 0 | `NegativeArraySizeException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuilder#StringBuilder, java.lang.StringBuilder#StringBuilder-CharSequence, java.lang.StringBuilder#StringBuilder-String, java.lang.StringBuilder#StringBuilder-int}}

## 参见

- {{Jref java.lang.StringBuilder#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuilder#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuilder`](../index.md) —— 这个类型的全部成员
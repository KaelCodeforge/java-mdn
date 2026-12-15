---
title: StringBuffer(...)
compat: java.lang.StringBuffer#constructors
generated: true
---

# StringBuffer(...)

`StringBuffer` 的构造器重载组，共 4 个重载，参数形状见下面的签名块。

```java
public StringBuffer()
public StringBuffer(CharSequence seq)
public StringBuffer(String str)
public StringBuffer(int capacity)
```

> 规范原文：A thread-safe, mutable sequence of characters. A string buffer is like a String, but can be modified. At any point in time it contains some particular sequence of characters, but the length and content of the sequence can be changed through certain method calls. String buffers are safe for use by multiple threads. The methods are synchronized where necessary so that all the operations on any parti…

> 其余重载：Constructs a string buffer that contains the same characters as the specified CharSequence. The initial capacity of the string buffer is 16 plus the length of the CharSequence argument. If the length of the specified CharSequence is less than or equal to zero, then an empty buffer of capacity 16 is…

> 其余重载：Constructs a string buffer initialized to the contents of the specified string. The initial capacity of the string buffer is 16 plus the length of the string argument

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

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.StringBuffer#StringBuffer, java.lang.StringBuffer#StringBuffer-CharSequence, java.lang.StringBuffer#StringBuffer-String, java.lang.StringBuffer#StringBuffer-int}}

## 参见

- {{Jref java.lang.StringBuffer#append-CharSequence}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.StringBuffer#appendCodePoint}} —— 同类的方法，放在一起看更清楚
- [`StringBuffer`](../index.md) —— 这个类型的全部成员
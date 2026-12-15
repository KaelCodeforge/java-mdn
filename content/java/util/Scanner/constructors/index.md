---
title: Scanner(...)
compat: java.util.Scanner#constructors
generated: true
---

# Scanner(...)

`Scanner` 的构造器重载组，共 10 个重载，参数形状见下面的签名块。

```java
public Scanner(java.io.File source)
public Scanner(java.io.File source, String charsetName)
public Scanner(java.io.InputStream source)
public Scanner(java.io.InputStream source, String charsetName)
public Scanner(java.nio.file.Path source)
public Scanner(java.nio.file.Path source, String charsetName)
public Scanner(Readable source)
public Scanner(java.nio.channels.ReadableByteChannel source)
```

共 10 个重载，上面列的是前 8 个，其余形状同类。

> 规范原文：Constructs a new Scanner that produces values scanned from the specified file. Bytes from the file are converted into characters using the underlying platform's charset

> 其余重载：Constructs a new Scanner that produces values scanned from the specified file. Bytes from the file are converted into characters using the specified charset

> 其余重载：Constructs a new Scanner that produces values scanned from the specified input stream. Bytes from the stream are converted into characters using the underlying platform's charset

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>source</code></dt>
<dd>A file to be scanned</dd>
<dt><code>charsetName</code></dt>
<dd>The encoding type used to convert bytes from the file into characters to be scanned</dd>
</dl>

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if source is not found | `FileNotFoundException` |
| if the specified encoding is not found | `IllegalArgumentException` |
| if an I/O error occurs opening source | `IOException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Scanner#Scanner-File, java.util.Scanner#Scanner-File-String, java.util.Scanner#Scanner-InputStream, java.util.Scanner#Scanner-InputStream-String, java.util.Scanner#Scanner-Path, java.util.Scanner#Scanner-Path-String, java.util.Scanner#Scanner-Readable, java.util.Scanner#Scanner-ReadableByteChannel, java.util.Scanner#Scanner-ReadableByteChannel-String, java.util.Scanner#Scanner-String}}

## 参见

- {{Jref java.util.Scanner#close}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Scanner#delimiter}} —— 同类的方法，放在一起看更清楚
- [`Scanner`](../index.md) —— 这个类型的全部成员